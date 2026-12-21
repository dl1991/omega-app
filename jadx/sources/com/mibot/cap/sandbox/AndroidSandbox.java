package com.mibot.cap.sandbox;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.util.Log;
import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.cap.web.UploadStaging;
import com.mibot.chat.SharedFile;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.cap.sandbox.CommandResult;
import com.mibot.core.cap.sandbox.PhoneCommandHandler;
import com.mibot.core.cap.sandbox.SandboxPort;
import com.mibot.core.cap.sandbox.SandboxProcess;
import com.mibot.core.cap.sandbox.SandboxStatus;
import com.mibot.core.cap.sandbox.ShareRules;
import com.mibot.core.cap.web.WebLimitsKt;
import com.mibot.core.knowledge.ScriptEntry;
import com.mibot.core.knowledge.ScriptManifest;
import com.mibot.core.workspace.GatedFile;
import com.mibot.core.workspace.SandboxError;
import com.mibot.core.workspace.SandboxPaths;
import com.mibot.core.workspace.SandboxTree;
import com.mibot.core.workspace.WorkspaceFileGate;
import com.mibot.core.workspace.WorkspacePathCheck;
import com.mibot.settings.NetProxyStore;
import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import com.openminis.app.ui.navigation.Routes;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.time.DurationKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.InterruptibleKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.apache.commons.compress.archivers.zip.UnixStat;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: AndroidSandbox.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u0000 w2\u00020\u0001:\u0002vwB\u008d\u0002\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012,\b\u0002\u0010\r\u001a&\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u000e\u0012\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u001e\b\u0002\u0010\u0016\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0014\u0012\u001a\b\u0002\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00190\u00180\u0005\u0012\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0005\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\u0005\u0012\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0005¢\u0006\u0004\b\u001f\u0010 B/\b\u0016\u0012\u0006\u0010!\u001a\u00020\"\u0012\u0006\u0010#\u001a\u00020$\u0012\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u001f\u0010%J\b\u00101\u001a\u00020\u0006H\u0016J\b\u00102\u001a\u00020\u000bH\u0016J\u0016\u00103\u001a\u00020\u00062\u0006\u00104\u001a\u000205H\u0096@¢\u0006\u0002\u00106JJ\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\t2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010;\u001a\u0004\u0018\u00010\t2\u0006\u00104\u001a\u0002052\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00150\u0014H\u0096@¢\u0006\u0002\u0010=JT\u0010>\u001a\u0002082\u0006\u00109\u001a\u00020\t2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010;\u001a\u0004\u0018\u00010\t2\u0006\u00104\u001a\u0002052\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00150\u00142\b\u0010?\u001a\u0004\u0018\u00010@H\u0096@¢\u0006\u0002\u0010AJ.\u0010B\u001a\u00020C2\u0006\u00109\u001a\u00020\t2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010;\u001a\u0004\u0018\u00010\tH\u0096@¢\u0006\u0002\u0010DJ\"\u0010E\u001a\u0004\u0018\u00010F2\u0006\u00109\u001a\u00020\t2\u0006\u0010G\u001a\u00020\t2\u0006\u0010H\u001a\u00020\u000bH\u0016J.\u0010M\u001a\u0010\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020\t\u0018\u00010N2\u0006\u00109\u001a\u00020\t2\u0006\u0010O\u001a\u00020\t2\u0006\u0010H\u001a\u00020\u000bH\u0016J\u0016\u0010P\u001a\u00020Q2\u0006\u00109\u001a\u00020\t2\u0006\u0010G\u001a\u00020\tJ\u001e\u0010R\u001a\u00020\t2\u0006\u0010S\u001a\u00020F2\u0006\u0010T\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010UJ\u0010\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020WH\u0002J\u001e\u0010Y\u001a\u0010\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020\t\u0018\u00010N2\u0006\u0010S\u001a\u00020FH\u0002J\b\u0010Z\u001a\u000205H\u0016J\u0010\u0010[\u001a\u0002052\u0006\u00109\u001a\u00020\tH\u0016J\u0018\u0010\\\u001a\u00020\t2\u0006\u00109\u001a\u00020\t2\u0006\u0010]\u001a\u00020\tH\u0016J\u0016\u0010^\u001a\b\u0012\u0004\u0012\u00020_0\b2\u0006\u0010`\u001a\u00020\tH\u0016J\u000e\u0010a\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010bJ\b\u0010h\u001a\u00020\u0015H\u0002J\u001e\u0010i\u001a\u00020\u000b2\u0006\u0010`\u001a\u00020\t2\u0006\u0010S\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010jJ6\u0010k\u001a\u00020l2\u0006\u00109\u001a\u00020\t2\u0006\u0010m\u001a\u00020\u000b2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00150\u00142\b\u0010?\u001a\u0004\u0018\u00010@H\u0002J%\u0010n\u001a\u00020\u000b2\u0006\u0010o\u001a\u00020p2\u0006\u0010q\u001a\u0002052\u0006\u0010r\u001a\u00020pH\u0000¢\u0006\u0002\bsJ\u000e\u0010t\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J\b\u0010u\u001a\u00020\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R4\u0010\r\u001a&\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010&R\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0016\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0014X\u0082\u0004¢\u0006\u0004\n\u0002\u0010'R \u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00190\u00180\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\u00020)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u0002000/X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010I\u001a\u00020J8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010LR\u001d\u0010c\u001a\u0004\u0018\u00010\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bd\u0010e¨\u0006x"}, d2 = {"Lcom/mibot/cap/sandbox/AndroidSandbox;", "Lcom/mibot/core/cap/sandbox/SandboxPort;", "dirs", "Lcom/mibot/cap/sandbox/SandboxDirs;", "currentStatus", "Lkotlin/Function0;", "Lcom/mibot/core/cap/sandbox/SandboxStatus;", "dnsServers", "", "", "bridges", "", "version", "exporter", "Lkotlin/Function3;", "Lcom/mibot/core/workspace/GatedFile;", "Lkotlin/coroutines/Continuation;", "Lcom/mibot/chat/SharedFile;", "", "onShared", "Lkotlin/Function1;", "", "sync", "skillFiles", "", "", "startPreparing", "Lkotlinx/coroutines/Job;", "allowNetwork", "proxy", "clientScript", "<init>", "(Lcom/mibot/cap/sandbox/SandboxDirs;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLjava/lang/String;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "context", "Landroid/content/Context;", "state", "Lcom/mibot/cap/sandbox/SandboxState;", "(Landroid/content/Context;Lcom/mibot/cap/sandbox/SandboxState;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/jvm/functions/Function3;", "Lkotlin/jvm/functions/Function1;", "tree", "Lcom/mibot/core/workspace/SandboxTree;", "getTree", "()Lcom/mibot/core/workspace/SandboxTree;", "quota", "Lcom/mibot/cap/sandbox/ShareQuota;", "sizes", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/mibot/cap/sandbox/AndroidSandbox$SizeEntry;", NotificationCompat.CATEGORY_STATUS, "networkAllowed", "awaitReady", "timeoutMs", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "run", "Lcom/mibot/core/cap/sandbox/CommandResult;", "workspace", "argv", "cwd", "onProgress", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runWithPhone", "phone", "Lcom/mibot/core/cap/sandbox/PhoneCommandHandler;", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;JLkotlin/jvm/functions/Function1;Lcom/mibot/core/cap/sandbox/PhoneCommandHandler;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openProcess", "Lcom/mibot/core/cap/sandbox/SandboxProcess;", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hostPath", "Ljava/io/File;", "sandboxPath", "forWrite", "files", "Lcom/mibot/core/workspace/WorkspaceFileGate;", "getFiles", "()Lcom/mibot/core/workspace/WorkspaceFileGate;", "hostRoot", "Lkotlin/Pair;", "normalized", "uploadCheck", "Lcom/mibot/core/workspace/WorkspacePathCheck;", "share", "file", HintConstants.AUTOFILL_HINT_NAME, "(Ljava/io/File;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mapExportError", "", "e", "workspaceOf", "freeBytes", "workspaceBytes", "saveOutput", "text", "scriptManifest", "Lcom/mibot/core/knowledge/ScriptEntry;", "skillPath", "prepare", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bundledClient", "getBundledClient", "()[B", "bundledClient$delegate", "Lkotlin/Lazy;", "syncClientScript", "verifyScript", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bridgeFor", "Lcom/mibot/cap/sandbox/SandboxBridge;", Routes.NETWORK, "launcherTimedOut", "exitCode", "", "durationMs", "timeoutSec", "launcherTimedOut$app_githubDebug", "standIns", "writeResolvConf", "SizeEntry", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidSandbox implements SandboxPort {
    private final Function0<Boolean> allowNetwork;
    private final boolean bridges;

    /* JADX INFO: renamed from: bundledClient$delegate, reason: from kotlin metadata */
    private final Lazy bundledClient;
    private final Function0<byte[]> clientScript;
    private final Function0<SandboxStatus> currentStatus;
    private final SandboxDirs dirs;
    private final Function0<List<String>> dnsServers;
    private final Function3<GatedFile, String, Continuation<? super SharedFile>, Object> exporter;
    private final Function1<SharedFile, Unit> onShared;
    private final Function0<String> proxy;
    private final ShareQuota quota;
    private final ConcurrentHashMap<String, SizeEntry> sizes;
    private final Function0<Map<String, byte[]>> skillFiles;
    private final Function0<Job> startPreparing;
    private final Function1<Continuation<? super Unit>, Object> sync;
    private final String version;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Regex OUT_NAME = new Regex("^out-(\\d+)\\.txt$");

    /* JADX INFO: renamed from: com.mibot.cap.sandbox.AndroidSandbox$awaitReady$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidSandbox.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.sandbox.AndroidSandbox", f = "AndroidSandbox.kt", i = {0}, l = {142}, m = "awaitReady", n = {"this"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSandbox.this.awaitReady(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.sandbox.AndroidSandbox$openProcess$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSandbox.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.sandbox.AndroidSandbox", f = "AndroidSandbox.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2}, l = {213, 215, 217}, m = "openProcess", n = {"this", "workspace", "argv", "rel", Routes.NETWORK, "this", "workspace", "argv", "rel", "started", Routes.NETWORK, "started", "lease"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1"})
    static final class C09441 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C09441(Continuation<? super C09441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSandbox.this.openProcess(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.sandbox.AndroidSandbox$prepare$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSandbox.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.sandbox.AndroidSandbox", f = "AndroidSandbox.kt", i = {}, l = {359}, m = "prepare", n = {}, s = {})
    static final class C09451 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09451(Continuation<? super C09451> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSandbox.this.prepare(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.sandbox.AndroidSandbox$runWithPhone$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSandbox.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.sandbox.AndroidSandbox", f = "AndroidSandbox.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1}, l = {159, 162}, m = "runWithPhone", n = {"this", "workspace", "argv", "onProgress", "phone", "rel", "timeoutMs", Routes.NETWORK, "this", "workspace", Routes.NETWORK, "timeoutSec"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "I$0", "L$0", "L$1", "I$0", "I$1"})
    static final class C09461 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C09461(Continuation<? super C09461> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSandbox.this.runWithPhone(null, null, null, 0L, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.sandbox.AndroidSandbox$share$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSandbox.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.sandbox.AndroidSandbox", f = "AndroidSandbox.kt", i = {0, 0, 0, 1, 1, 1, 2, 2}, l = {287, 289, 294}, m = "share", n = {"this", HintConstants.AUTOFILL_HINT_NAME, "export", "this", HintConstants.AUTOFILL_HINT_NAME, "export", "this", "reserved"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "J$0"})
    static final class C09471 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C09471(Continuation<? super C09471> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSandbox.this.share(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.sandbox.AndroidSandbox$verifyScript$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSandbox.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.sandbox.AndroidSandbox", f = "AndroidSandbox.kt", i = {0, 0, 0, 1, 1, 1}, l = {377, 378, 379}, m = "verifyScript", n = {"this", "rel", "expected", "this", "rel", "expected"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    static final class C09491 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C09491(Continuation<? super C09491> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSandbox.this.verifyScript(null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidSandbox(SandboxDirs dirs, Function0<? extends SandboxStatus> currentStatus, Function0<? extends List<String>> dnsServers, boolean bridges, String version, Function3<? super GatedFile, ? super String, ? super Continuation<? super SharedFile>, ? extends Object> function3, Function1<? super SharedFile, Unit> onShared, Function1<? super Continuation<? super Unit>, ? extends Object> sync, Function0<? extends Map<String, byte[]>> skillFiles, Function0<? extends Job> startPreparing, Function0<Boolean> function0, Function0<String> proxy, Function0<byte[]> clientScript) {
        Intrinsics.checkNotNullParameter(dirs, "dirs");
        Intrinsics.checkNotNullParameter(currentStatus, "currentStatus");
        Intrinsics.checkNotNullParameter(dnsServers, "dnsServers");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(onShared, "onShared");
        Intrinsics.checkNotNullParameter(sync, "sync");
        Intrinsics.checkNotNullParameter(skillFiles, "skillFiles");
        Intrinsics.checkNotNullParameter(startPreparing, "startPreparing");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(clientScript, "clientScript");
        this.dirs = dirs;
        this.currentStatus = currentStatus;
        this.dnsServers = dnsServers;
        this.bridges = bridges;
        this.version = version;
        this.exporter = function3;
        this.onShared = onShared;
        this.sync = sync;
        this.skillFiles = skillFiles;
        this.startPreparing = startPreparing;
        this.allowNetwork = function0;
        this.proxy = proxy;
        this.clientScript = clientScript;
        this.quota = new ShareQuota(0, 0L, 3, null);
        this.sizes = new ConcurrentHashMap<>();
        this.bundledClient = LazyKt.lazy(this.clientScript);
    }

    public /* synthetic */ AndroidSandbox(SandboxDirs sandboxDirs, Function0 function0, Function0 function1, boolean z, String str, Function3 function3, Function1 function2, Function1 function4, Function0 function5, Function0 function6, Function0 function7, Function0 function8, Function0 function9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(sandboxDirs, function0, function1, (i & 8) != 0 ? false : z, (i & 16) != 0 ? "" : str, (i & 32) != 0 ? null : function3, (i & 64) != 0 ? new Function1() { // from class: com.mibot.cap.sandbox.AndroidSandbox$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AndroidSandbox._init_$lambda$0((SharedFile) obj);
            }
        } : function2, (i & 128) != 0 ? new AnonymousClass2(null) : function4, (i & 256) != 0 ? new Function0() { // from class: com.mibot.cap.sandbox.AndroidSandbox$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MapsKt.emptyMap();
            }
        } : function5, (i & 512) != 0 ? new Function0() { // from class: com.mibot.cap.sandbox.AndroidSandbox.4
            @Override // kotlin.jvm.functions.Function0
            public final Void invoke() {
                return null;
            }
        } : function6, (i & 1024) != 0 ? null : function7, (i & 2048) != 0 ? new Function0() { // from class: com.mibot.cap.sandbox.AndroidSandbox$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidSandbox._init_$lambda$2();
            }
        } : function8, (i & 4096) != 0 ? new Function0() { // from class: com.mibot.cap.sandbox.AndroidSandbox.6
            @Override // kotlin.jvm.functions.Function0
            public final Void invoke() {
                return null;
            }
        } : function9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(SharedFile it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.mibot.cap.sandbox.AndroidSandbox$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidSandbox.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.sandbox.AndroidSandbox$2", f = "AndroidSandbox.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$2() {
        return "";
    }

    @Override // com.mibot.core.cap.sandbox.SandboxPort
    public SandboxTree getTree() {
        return this.dirs.getTree();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AndroidSandbox(final Context context, final SandboxState state, Function1<? super SharedFile, Unit> onShared) {
        this(new SandboxDirs(context), new Function0() { // from class: com.mibot.cap.sandbox.AndroidSandbox$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidSandbox._init_$lambda$4(state);
            }
        }, new Function0() { // from class: com.mibot.cap.sandbox.AndroidSandbox$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidSandbox._init_$lambda$5(context);
            }
        }, true, INSTANCE.versionOf(context), new AnonymousClass10(new ShareExporter(context)), onShared, new AnonymousClass11(context, state, null), new Function0() { // from class: com.mibot.cap.sandbox.AndroidSandbox$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidSandbox._init_$lambda$6();
            }
        }, new Function0() { // from class: com.mibot.cap.sandbox.AndroidSandbox$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidSandbox._init_$lambda$7(context);
            }
        }, new Function0() { // from class: com.mibot.cap.sandbox.AndroidSandbox$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(state.getNetworkAllowed());
            }
        }, new Function0() { // from class: com.mibot.cap.sandbox.AndroidSandbox$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidSandbox._init_$lambda$9(context);
            }
        }, new Function0() { // from class: com.mibot.cap.sandbox.AndroidSandbox$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidSandbox._init_$lambda$11(context);
            }
        });
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onShared, "onShared");
    }

    public /* synthetic */ AndroidSandbox(Context context, SandboxState sandboxState, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, sandboxState, (i & 4) != 0 ? new Function1() { // from class: com.mibot.cap.sandbox.AndroidSandbox$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AndroidSandbox._init_$lambda$3((SharedFile) obj);
            }
        } : function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$3(SharedFile it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.mibot.cap.sandbox.AndroidSandbox$10, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidSandbox.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass10 extends FunctionReferenceImpl implements Function3<GatedFile, String, Continuation<? super SharedFile>, Object>, SuspendFunction {
        AnonymousClass10(Object obj) {
            super(3, obj, ShareExporter.class, "export", "export(Lcom/mibot/core/workspace/GatedFile;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(GatedFile p0, String p1, Continuation<? super SharedFile> continuation) {
            return ((ShareExporter) this.receiver).export(p0, p1, continuation);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.sandbox.AndroidSandbox$11, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidSandbox.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.sandbox.AndroidSandbox$11", f = "AndroidSandbox.kt", i = {}, l = {121}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass11 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ SandboxState $state;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass11(Context context, SandboxState sandboxState, Continuation<? super AnonymousClass11> continuation) {
            super(1, continuation);
            this.$context = context;
            this.$state = sandboxState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass11(this.$context, this.$state, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass11) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$0(SandboxState $state) {
            return $state.getStatus().getValue() instanceof SandboxStatus.Ready;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    SkillsSync skillsSync = SkillsSync.INSTANCE;
                    SandboxDirs sandboxDirs = new SandboxDirs(this.$context);
                    final SandboxState sandboxState = this.$state;
                    this.label = 1;
                    if (SkillsSync.sync$default(skillsSync, sandboxDirs, null, new Function0() { // from class: com.mibot.cap.sandbox.AndroidSandbox$11$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(AndroidSandbox.AnonymousClass11.invokeSuspend$lambda$0(sandboxState));
                        }
                    }, this, 2, null) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final SandboxStatus _init_$lambda$4(SandboxState $state) {
        return $state.getStatus().getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List _init_$lambda$5(Context $context) {
        return INSTANCE.dns$app_githubDebug($context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map _init_$lambda$6() {
        return SkillsSync.INSTANCE.getBundled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Job _init_$lambda$7(Context $context) {
        return RuntimePreparer.INSTANCE.ensure($context, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$9(Context $context) {
        return NetProxyStore.INSTANCE.get($context).get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] _init_$lambda$11(Context $context) throws IOException {
        InputStream inputStreamOpen = $context.getAssets().open("sandbox/mika");
        try {
            InputStream it = inputStreamOpen;
            Intrinsics.checkNotNull(it);
            byte[] bytes = ByteStreamsKt.readBytes(it);
            CloseableKt.closeFinally(inputStreamOpen, null);
            return bytes;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(inputStreamOpen, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: AndroidSandbox.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/mibot/cap/sandbox/AndroidSandbox$SizeEntry;", "", "bytes", "", MainScreenWatch.KEY_AT, "<init>", "(JJ)V", "getBytes", "()J", "getAt", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class SizeEntry {
        private final long at;
        private final long bytes;

        public SizeEntry(long bytes, long at) {
            this.bytes = bytes;
            this.at = at;
        }

        public final long getAt() {
            return this.at;
        }

        public final long getBytes() {
            return this.bytes;
        }
    }

    @Override // com.mibot.core.cap.sandbox.SandboxPort
    public SandboxStatus status() {
        return this.currentStatus.invoke();
    }

    @Override // com.mibot.core.cap.sandbox.SandboxPort
    public boolean networkAllowed() {
        Function0<Boolean> function0 = this.allowNetwork;
        return function0 != null ? function0.invoke().booleanValue() : SandboxPort.DefaultImpls.networkAllowed(this);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.cap.sandbox.SandboxPort
    public Object awaitReady(long timeoutMs, Continuation<? super SandboxStatus> continuation) {
        AnonymousClass1 anonymousClass1;
        AndroidSandbox androidSandbox;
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
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                SandboxStatus s = status();
                if ((s instanceof SandboxStatus.Ready) || (s instanceof SandboxStatus.Unsupported)) {
                    return s;
                }
                Job job = this.startPreparing.invoke();
                if (job == null) {
                    return status();
                }
                C09422 c09422 = new C09422(job, null);
                anonymousClass1.L$0 = this;
                anonymousClass1.label = 1;
                if (TimeoutKt.withTimeoutOrNull(timeoutMs, c09422, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                androidSandbox = this;
                break;
                break;
            case 1:
                androidSandbox = (AndroidSandbox) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return androidSandbox.status();
    }

    /* JADX INFO: renamed from: com.mibot.cap.sandbox.AndroidSandbox$awaitReady$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSandbox.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.sandbox.AndroidSandbox$awaitReady$2", f = "AndroidSandbox.kt", i = {}, l = {142}, m = "invokeSuspend", n = {}, s = {})
    static final class C09422 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Job $job;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09422(Job job, Continuation<? super C09422> continuation) {
            super(2, continuation);
            this.$job = job;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C09422(this.$job, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09422) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (this.$job.join(this) == coroutine_suspended) {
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

    @Override // com.mibot.core.cap.sandbox.SandboxPort
    public Object run(String workspace, List<String> list, String cwd, long timeoutMs, Function1<? super String, Unit> function1, Continuation<? super CommandResult> continuation) {
        return runWithPhone(workspace, list, cwd, timeoutMs, function1, null, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:49:0x0114 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x0115  */
    /* JADX WARN: Code duplicated, block: B:53:0x013a  */
    /* JADX WARN: Code duplicated, block: B:54:0x013d  */
    /* JADX WARN: Code duplicated, block: B:57:0x016f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x0170  */
    /* JADX WARN: Code duplicated, block: B:61:0x0190  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:70:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:73:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:77:0x0201  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x020a  */
    /* JADX WARN: Code duplicated, block: B:81:0x020d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0215  */
    /* JADX WARN: Code duplicated, block: B:85:0x0218  */
    /* JADX WARN: Code duplicated, block: B:87:0x021c  */
    /* JADX WARN: Code duplicated, block: B:90:0x0227  */
    /* JADX WARN: Code duplicated, block: B:93:0x0233  */
    /* JADX WARN: Code duplicated, block: B:94:0x0236  */
    @Override // com.mibot.core.cap.sandbox.SandboxPort
    public Object runWithPhone(String str, List<String> list, String str2, long j, Function1<? super String, Unit> function1, PhoneCommandHandler phoneCommandHandler, Continuation<? super CommandResult> continuation) throws SandboxError {
        C09461 c09461;
        List<String> list2;
        Function1<? super String, Unit> function2;
        long timeoutMs;
        String workspace;
        PhoneCommandHandler phone;
        String n;
        String rel;
        AndroidSandbox androidSandbox;
        int i;
        String rel2;
        int timeoutSec;
        boolean z;
        Object objShared;
        int timeoutSec2;
        String workspace2;
        AndroidSandbox androidSandbox2;
        ProcOutcome o;
        String text;
        boolean z2;
        boolean timedOut;
        int exitCode;
        boolean z3;
        boolean z4;
        boolean z5;
        String reason;
        if (continuation instanceof C09461) {
            c09461 = (C09461) continuation;
            if ((c09461.label & Integer.MIN_VALUE) != 0) {
                c09461.label -= Integer.MIN_VALUE;
            } else {
                c09461 = new C09461(continuation);
            }
        } else {
            c09461 = new C09461(continuation);
        }
        Object $result = c09461.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09461.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                list2 = list;
                function2 = function1;
                timeoutMs = j;
                workspace = str;
                String c = str2;
                phone = phoneCommandHandler;
                SandboxStatus sandboxStatusStatus = status();
                SandboxStatus.Ready ready = sandboxStatusStatus instanceof SandboxStatus.Ready ? (SandboxStatus.Ready) sandboxStatusStatus : null;
                int i2 = (ready == null || !ready.getNetwork()) ? 0 : 1;
                if (c != null) {
                    if (!(c.length() > 0)) {
                        c = null;
                    }
                    if (c != null) {
                        String n2 = SandboxPaths.normalize$default(SandboxPaths.INSTANCE, c, null, 2, null);
                        if (n2 != null) {
                            if (!SandboxPaths.INSTANCE.isWritable(n2)) {
                                n2 = null;
                            }
                            n = n2 != null ? StringsKt.trimStart(StringsKt.removePrefix(n2, (CharSequence) SandboxPaths.WORKSPACE), IOUtils.DIR_SEPARATOR_UNIX) : null;
                        }
                        throw new SandboxError(WorkspaceFileGate.OUTSIDE, "cwd must be a directory inside /workspace.", true);
                    }
                    if (n == null) {
                        n = "";
                    }
                    rel = n;
                    c09461.L$0 = this;
                    c09461.L$1 = workspace;
                    c09461.L$2 = list2;
                    c09461.L$3 = function2;
                    c09461.L$4 = phone;
                    c09461.L$5 = rel;
                    c09461.J$0 = timeoutMs;
                    c09461.I$0 = i2;
                    c09461.label = 1;
                    if (prepare(c09461) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    androidSandbox = this;
                    i = i2;
                    rel2 = rel;
                    C09461 c09462 = c09461;
                    timeoutSec = (int) RangesKt.coerceIn((((long) 999) + timeoutMs) / ((long) 1000), 1L, 3600L);
                    SandboxTree tree = androidSandbox.getTree();
                    if (i != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    AndroidSandbox$runWithPhone$o$1 androidSandbox$runWithPhone$o$1 = new AndroidSandbox$runWithPhone$o$1(androidSandbox, rel2, timeoutSec, z, list2, workspace, function2, phone, null);
                    c09462.L$0 = androidSandbox;
                    c09462.L$1 = workspace;
                    c09462.L$2 = null;
                    c09462.L$3 = null;
                    c09462.L$4 = null;
                    c09462.L$5 = null;
                    c09462.I$0 = i;
                    c09462.I$1 = timeoutSec;
                    c09462.label = 2;
                    objShared = tree.shared(androidSandbox$runWithPhone$o$1, c09462);
                    if (objShared == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    timeoutSec2 = timeoutSec;
                    workspace2 = workspace;
                    androidSandbox2 = androidSandbox;
                    o = (ProcOutcome) objShared;
                    androidSandbox2.sizes.remove(workspace2);
                    text = new String(o.getOutput(), Charsets.UTF_8);
                    if (o.getExitCode() == 125) {
                        String str3 = (String) SequencesKt.lastOrNull(StringsKt.lineSequence(StringsKt.trimEnd((CharSequence) text).toString()));
                        reason = str3 != null ? str3 : "";
                        z2 = false;
                        if (StringsKt.startsWith$default(reason, "mikarun: network isolation unavailable", false, 2, (Object) null)) {
                            throw new SandboxError("sandbox_network_isolation_unavailable", "The sandbox cannot cut off the network on this device, so commands are refused while network access is off. (" + reason + ")", false, 4, null);
                        }
                    } else {
                        z2 = false;
                    }
                    if (!o.getTimedOut() || androidSandbox2.launcherTimedOut$app_githubDebug(o.getExitCode(), o.getDurationMs(), timeoutSec2)) {
                        timedOut = true;
                    } else {
                        timedOut = z2;
                    }
                    if (o.getTimedOut()) {
                        exitCode = ConfigOffloadHandler.EXIT_TIMEOUT;
                    } else {
                        exitCode = o.getExitCode();
                    }
                    int i3 = exitCode;
                    if (timedOut) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (timedOut && o.getExitCode() == 137) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                    long durationMs = o.getDurationMs();
                    long droppedBytes = o.getDroppedBytes();
                    if (i != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    return new CommandResult(i3, z3, z4, durationMs, text, droppedBytes, z5);
                }
                if (n == null) {
                    n = "";
                }
                rel = n;
                c09461.L$0 = this;
                c09461.L$1 = workspace;
                c09461.L$2 = list2;
                c09461.L$3 = function2;
                c09461.L$4 = phone;
                c09461.L$5 = rel;
                c09461.J$0 = timeoutMs;
                c09461.I$0 = i2;
                c09461.label = 1;
                if (prepare(c09461) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                androidSandbox = this;
                i = i2;
                rel2 = rel;
                C09461 c09463 = c09461;
                timeoutSec = (int) RangesKt.coerceIn((((long) 999) + timeoutMs) / ((long) 1000), 1L, 3600L);
                SandboxTree tree2 = androidSandbox.getTree();
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                AndroidSandbox$runWithPhone$o$1 androidSandbox$runWithPhone$o$2 = new AndroidSandbox$runWithPhone$o$1(androidSandbox, rel2, timeoutSec, z, list2, workspace, function2, phone, null);
                c09463.L$0 = androidSandbox;
                c09463.L$1 = workspace;
                c09463.L$2 = null;
                c09463.L$3 = null;
                c09463.L$4 = null;
                c09463.L$5 = null;
                c09463.I$0 = i;
                c09463.I$1 = timeoutSec;
                c09463.label = 2;
                objShared = tree2.shared(androidSandbox$runWithPhone$o$2, c09463);
                if (objShared == coroutine_suspended) {
                    return coroutine_suspended;
                }
                timeoutSec2 = timeoutSec;
                workspace2 = workspace;
                androidSandbox2 = androidSandbox;
                o = (ProcOutcome) objShared;
                androidSandbox2.sizes.remove(workspace2);
                text = new String(o.getOutput(), Charsets.UTF_8);
                if (o.getExitCode() == 125) {
                    String str4 = (String) SequencesKt.lastOrNull(StringsKt.lineSequence(StringsKt.trimEnd((CharSequence) text).toString()));
                    reason = str4 != null ? str4 : "";
                    z2 = false;
                    if (StringsKt.startsWith$default(reason, "mikarun: network isolation unavailable", false, 2, (Object) null)) {
                        throw new SandboxError("sandbox_network_isolation_unavailable", "The sandbox cannot cut off the network on this device, so commands are refused while network access is off. (" + reason + ")", false, 4, null);
                    }
                } else {
                    z2 = false;
                }
                if (o.getTimedOut()) {
                    timedOut = true;
                } else {
                    timedOut = true;
                }
                if (o.getTimedOut()) {
                    exitCode = ConfigOffloadHandler.EXIT_TIMEOUT;
                } else {
                    exitCode = o.getExitCode();
                }
                int i4 = exitCode;
                if (timedOut) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (timedOut) {
                    z4 = z2;
                } else {
                    z4 = z2;
                }
                long durationMs2 = o.getDurationMs();
                long droppedBytes2 = o.getDroppedBytes();
                if (i != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                return new CommandResult(i4, z3, z4, durationMs2, text, droppedBytes2, z5);
            case 1:
                i = c09461.I$0;
                timeoutMs = c09461.J$0;
                String rel3 = (String) c09461.L$5;
                phone = (PhoneCommandHandler) c09461.L$4;
                function2 = (Function1) c09461.L$3;
                list2 = (List) c09461.L$2;
                workspace = (String) c09461.L$1;
                androidSandbox = (AndroidSandbox) c09461.L$0;
                ResultKt.throwOnFailure($result);
                rel2 = rel3;
                C09461 c09464 = c09461;
                timeoutSec = (int) RangesKt.coerceIn((((long) 999) + timeoutMs) / ((long) 1000), 1L, 3600L);
                SandboxTree tree3 = androidSandbox.getTree();
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                AndroidSandbox$runWithPhone$o$1 androidSandbox$runWithPhone$o$3 = new AndroidSandbox$runWithPhone$o$1(androidSandbox, rel2, timeoutSec, z, list2, workspace, function2, phone, null);
                c09464.L$0 = androidSandbox;
                c09464.L$1 = workspace;
                c09464.L$2 = null;
                c09464.L$3 = null;
                c09464.L$4 = null;
                c09464.L$5 = null;
                c09464.I$0 = i;
                c09464.I$1 = timeoutSec;
                c09464.label = 2;
                objShared = tree3.shared(androidSandbox$runWithPhone$o$3, c09464);
                if (objShared == coroutine_suspended) {
                    return coroutine_suspended;
                }
                timeoutSec2 = timeoutSec;
                workspace2 = workspace;
                androidSandbox2 = androidSandbox;
                o = (ProcOutcome) objShared;
                androidSandbox2.sizes.remove(workspace2);
                text = new String(o.getOutput(), Charsets.UTF_8);
                if (o.getExitCode() == 125) {
                    String str5 = (String) SequencesKt.lastOrNull(StringsKt.lineSequence(StringsKt.trimEnd((CharSequence) text).toString()));
                    reason = str5 != null ? str5 : "";
                    z2 = false;
                    if (StringsKt.startsWith$default(reason, "mikarun: network isolation unavailable", false, 2, (Object) null)) {
                        throw new SandboxError("sandbox_network_isolation_unavailable", "The sandbox cannot cut off the network on this device, so commands are refused while network access is off. (" + reason + ")", false, 4, null);
                    }
                } else {
                    z2 = false;
                }
                if (o.getTimedOut()) {
                    timedOut = true;
                } else {
                    timedOut = true;
                }
                if (o.getTimedOut()) {
                    exitCode = ConfigOffloadHandler.EXIT_TIMEOUT;
                } else {
                    exitCode = o.getExitCode();
                }
                int i5 = exitCode;
                if (timedOut) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (timedOut) {
                    z4 = z2;
                } else {
                    z4 = z2;
                }
                long durationMs3 = o.getDurationMs();
                long droppedBytes3 = o.getDroppedBytes();
                if (i != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                return new CommandResult(i5, z3, z4, durationMs3, text, droppedBytes3, z5);
            case 2:
                timeoutSec2 = c09461.I$1;
                i = c09461.I$0;
                workspace2 = (String) c09461.L$1;
                androidSandbox2 = (AndroidSandbox) c09461.L$0;
                ResultKt.throwOnFailure($result);
                objShared = $result;
                o = (ProcOutcome) objShared;
                androidSandbox2.sizes.remove(workspace2);
                text = new String(o.getOutput(), Charsets.UTF_8);
                if (o.getExitCode() == 125) {
                    String str6 = (String) SequencesKt.lastOrNull(StringsKt.lineSequence(StringsKt.trimEnd((CharSequence) text).toString()));
                    reason = str6 != null ? str6 : "";
                    z2 = false;
                    if (StringsKt.startsWith$default(reason, "mikarun: network isolation unavailable", false, 2, (Object) null)) {
                        throw new SandboxError("sandbox_network_isolation_unavailable", "The sandbox cannot cut off the network on this device, so commands are refused while network access is off. (" + reason + ")", false, 4, null);
                    }
                } else {
                    z2 = false;
                }
                if (o.getTimedOut()) {
                    timedOut = true;
                } else {
                    timedOut = true;
                }
                if (o.getTimedOut()) {
                    exitCode = ConfigOffloadHandler.EXIT_TIMEOUT;
                } else {
                    exitCode = o.getExitCode();
                }
                int i6 = exitCode;
                if (timedOut) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (timedOut) {
                    z4 = z2;
                } else {
                    z4 = z2;
                }
                long durationMs4 = o.getDurationMs();
                long droppedBytes4 = o.getDroppedBytes();
                if (i != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                return new CommandResult(i6, z3, z4, durationMs4, text, droppedBytes4, z5);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:56:0x0135 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x0136  */
    /* JADX WARN: Code duplicated, block: B:61:0x0145  */
    /* JADX WARN: Code duplicated, block: B:62:0x0148  */
    /* JADX WARN: Code duplicated, block: B:65:0x016e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x0185  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.mibot.core.cap.sandbox.SandboxPort
    public Object openProcess(String workspace, List<String> list, String str, Continuation<? super SandboxProcess> continuation) throws Throwable {
        C09441 c09441;
        String n;
        String workspace2;
        List<String> list2;
        String rel;
        AndroidSandbox androidSandbox;
        int i;
        final AtomicReference started;
        Object objLease;
        String rel2;
        AndroidSandbox androidSandbox2;
        SandboxTree.Lease lease;
        boolean z;
        Object objShared;
        SandboxTree.Lease lease2;
        Throwable e;
        Process p0;
        if (continuation instanceof C09441) {
            c09441 = (C09441) continuation;
            if ((c09441.label & Integer.MIN_VALUE) != 0) {
                c09441.label -= Integer.MIN_VALUE;
            } else {
                c09441 = new C09441(continuation);
            }
        } else {
            c09441 = new C09441(continuation);
        }
        C09441 c09442 = c09441;
        Object $result = c09442.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09442.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String c = str;
                SandboxStatus sandboxStatusStatus = status();
                SandboxStatus.Ready ready = sandboxStatusStatus instanceof SandboxStatus.Ready ? (SandboxStatus.Ready) sandboxStatusStatus : null;
                int i2 = (ready == null || !ready.getNetwork()) ? 0 : 1;
                if (c == null) {
                    n = null;
                } else {
                    if (!(c.length() > 0)) {
                        c = null;
                    }
                    if (c != null) {
                        String p1 = SandboxPaths.normalize$default(SandboxPaths.INSTANCE, c, null, 2, null);
                        if (p1 != null) {
                            if (!SandboxPaths.INSTANCE.isWritable(p1)) {
                                p1 = null;
                            }
                            if (p1 != null) {
                                String n2 = p1;
                                n = StringsKt.trimStart(StringsKt.removePrefix(n2, (CharSequence) SandboxPaths.WORKSPACE), IOUtils.DIR_SEPARATOR_UNIX);
                            }
                        }
                        throw new SandboxError(WorkspaceFileGate.OUTSIDE, "cwd must be a directory inside /workspace.", true);
                    }
                    n = null;
                }
                if (n == null) {
                    n = "";
                }
                c09442.L$0 = this;
                c09442.L$1 = workspace;
                c09442.L$2 = list;
                c09442.L$3 = n;
                c09442.I$0 = i2;
                c09442.label = 1;
                if (prepare(c09442) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                workspace2 = workspace;
                list2 = list;
                rel = n;
                int i3 = i2;
                androidSandbox = this;
                i = i3;
                started = new AtomicReference(null);
                SandboxTree tree = androidSandbox.getTree();
                Function0<Unit> function0 = new Function0() { // from class: com.mibot.cap.sandbox.AndroidSandbox$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AndroidSandbox.openProcess$lambda$18(started);
                    }
                };
                c09442.L$0 = androidSandbox;
                c09442.L$1 = workspace2;
                c09442.L$2 = list2;
                c09442.L$3 = rel;
                c09442.L$4 = started;
                c09442.I$0 = i;
                c09442.label = 2;
                objLease = tree.lease(function0, c09442);
                if (objLease == coroutine_suspended) {
                    return coroutine_suspended;
                }
                rel2 = rel;
                androidSandbox2 = androidSandbox;
                lease = (SandboxTree.Lease) objLease;
                try {
                    SandboxTree tree2 = androidSandbox2.getTree();
                    if (i != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    AndroidSandbox$openProcess$process$1 androidSandbox$openProcess$process$1 = new AndroidSandbox$openProcess$process$1(androidSandbox2, rel2, z, list2, workspace2, started, lease, null);
                    c09442.L$0 = started;
                    c09442.L$1 = lease;
                    c09442.L$2 = null;
                    c09442.L$3 = null;
                    c09442.L$4 = null;
                    c09442.label = 3;
                    objShared = tree2.shared(androidSandbox$openProcess$process$1, c09442);
                    if (objShared == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Process process = (Process) objShared;
                    Intrinsics.checkNotNull(process);
                    return new SandboxProcessHandle(process, lease);
                } catch (Throwable th) {
                    e = th;
                    lease2 = lease;
                    p0 = (Process) started.get();
                    if (p0 != null) {
                        AndroidSandboxKt.stopNow(p0);
                    }
                    lease2.close();
                    throw e;
                }
            case 1:
                i = c09442.I$0;
                rel = (String) c09442.L$3;
                list2 = (List) c09442.L$2;
                workspace2 = (String) c09442.L$1;
                androidSandbox = (AndroidSandbox) c09442.L$0;
                ResultKt.throwOnFailure($result);
                started = new AtomicReference(null);
                SandboxTree tree3 = androidSandbox.getTree();
                Function0<Unit> function1 = new Function0() { // from class: com.mibot.cap.sandbox.AndroidSandbox$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AndroidSandbox.openProcess$lambda$18(started);
                    }
                };
                c09442.L$0 = androidSandbox;
                c09442.L$1 = workspace2;
                c09442.L$2 = list2;
                c09442.L$3 = rel;
                c09442.L$4 = started;
                c09442.I$0 = i;
                c09442.label = 2;
                objLease = tree3.lease(function1, c09442);
                if (objLease == coroutine_suspended) {
                    return coroutine_suspended;
                }
                rel2 = rel;
                androidSandbox2 = androidSandbox;
                lease = (SandboxTree.Lease) objLease;
                SandboxTree tree4 = androidSandbox2.getTree();
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                AndroidSandbox$openProcess$process$1 androidSandbox$openProcess$process$2 = new AndroidSandbox$openProcess$process$1(androidSandbox2, rel2, z, list2, workspace2, started, lease, null);
                c09442.L$0 = started;
                c09442.L$1 = lease;
                c09442.L$2 = null;
                c09442.L$3 = null;
                c09442.L$4 = null;
                c09442.label = 3;
                objShared = tree4.shared(androidSandbox$openProcess$process$2, c09442);
                if (objShared == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Process process2 = (Process) objShared;
                Intrinsics.checkNotNull(process2);
                return new SandboxProcessHandle(process2, lease);
            case 2:
                i = c09442.I$0;
                started = (AtomicReference) c09442.L$4;
                String rel3 = (String) c09442.L$3;
                list2 = (List) c09442.L$2;
                workspace2 = (String) c09442.L$1;
                AndroidSandbox androidSandbox3 = (AndroidSandbox) c09442.L$0;
                ResultKt.throwOnFailure($result);
                objLease = $result;
                rel2 = rel3;
                androidSandbox2 = androidSandbox3;
                lease = (SandboxTree.Lease) objLease;
                SandboxTree tree5 = androidSandbox2.getTree();
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                AndroidSandbox$openProcess$process$1 androidSandbox$openProcess$process$3 = new AndroidSandbox$openProcess$process$1(androidSandbox2, rel2, z, list2, workspace2, started, lease, null);
                c09442.L$0 = started;
                c09442.L$1 = lease;
                c09442.L$2 = null;
                c09442.L$3 = null;
                c09442.L$4 = null;
                c09442.label = 3;
                objShared = tree5.shared(androidSandbox$openProcess$process$3, c09442);
                if (objShared == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Process process3 = (Process) objShared;
                Intrinsics.checkNotNull(process3);
                return new SandboxProcessHandle(process3, lease);
            case 3:
                lease2 = (SandboxTree.Lease) c09442.L$1;
                started = (AtomicReference) c09442.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    lease = lease2;
                    objShared = $result;
                    Process process4 = (Process) objShared;
                    Intrinsics.checkNotNull(process4);
                    return new SandboxProcessHandle(process4, lease);
                } catch (Throwable th2) {
                    e = th2;
                    p0 = (Process) started.get();
                    if (p0 != null) {
                        AndroidSandboxKt.stopNow(p0);
                    }
                    lease2.close();
                    throw e;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openProcess$lambda$18(AtomicReference $started) throws InterruptedException {
        Process p0 = (Process) $started.get();
        if (p0 != null) {
            AndroidSandboxKt.stopNow(p0);
        }
        return Unit.INSTANCE;
    }

    @Override // com.mibot.core.cap.sandbox.SandboxPort
    public File hostPath(String workspace, String sandboxPath, boolean forWrite) {
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(sandboxPath, "sandboxPath");
        String p = SandboxPaths.normalize$default(SandboxPaths.INSTANCE, sandboxPath, null, 2, null);
        if (p == null) {
            return null;
        }
        if (SandboxPaths.INSTANCE.isWritable(p)) {
            return SandboxPaths.INSTANCE.resolveHost(this.dirs.workspace(workspace), StringsKt.trimStart(StringsKt.removePrefix(p, (CharSequence) SandboxPaths.WORKSPACE), IOUtils.DIR_SEPARATOR_UNIX));
        }
        if (forWrite) {
            return null;
        }
        return SandboxPaths.INSTANCE.resolveHost(this.dirs.getSkills(), StringsKt.trimStart(StringsKt.removePrefix(p, (CharSequence) SandboxPaths.SKILLS), IOUtils.DIR_SEPARATOR_UNIX));
    }

    @Override // com.mibot.core.cap.sandbox.SandboxPort
    public WorkspaceFileGate getFiles() {
        return this.dirs.getGate();
    }

    @Override // com.mibot.core.cap.sandbox.SandboxPort
    public Pair<File, String> hostRoot(String workspace, String normalized, boolean forWrite) {
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(normalized, "normalized");
        if (SandboxPaths.INSTANCE.isWritable(normalized)) {
            File it = this.dirs.workspace(workspace);
            if (forWrite) {
                it.mkdirs();
            }
            return TuplesKt.to(it, StringsKt.trimStart(StringsKt.removePrefix(normalized, (CharSequence) SandboxPaths.WORKSPACE), IOUtils.DIR_SEPARATOR_UNIX));
        }
        if (forWrite) {
            return null;
        }
        return TuplesKt.to(this.dirs.getSkills(), StringsKt.trimStart(StringsKt.removePrefix(normalized, (CharSequence) SandboxPaths.SKILLS), IOUtils.DIR_SEPARATOR_UNIX));
    }

    public final WorkspacePathCheck uploadCheck(String workspace, String sandboxPath) {
        String n;
        Pair<File, String> pairHostRoot;
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(sandboxPath, "sandboxPath");
        if (hostPath(workspace, sandboxPath, true) != null && (n = SandboxPaths.normalize$default(SandboxPaths.INSTANCE, sandboxPath, null, 2, null)) != null && (pairHostRoot = hostRoot(workspace, n, false)) != null) {
            File root = pairHostRoot.component1();
            String rel = pairHostRoot.component2();
            try {
                WorkspaceFileGate.openRead$default(getFiles(), root, rel, null, 4, null).close();
                return WorkspacePathCheck.Ok;
            } catch (SandboxError e) {
                return Intrinsics.areEqual(e.getCode(), WorkspaceFileGate.OUTSIDE) ? WorkspacePathCheck.Outside : WorkspacePathCheck.NotFound;
            }
        }
        return WorkspacePathCheck.Outside;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00cd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00f2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:53:0x012b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mibot.core.cap.sandbox.SandboxPort
    public Object share(File file, String str, Continuation<? super String> continuation) throws SandboxError {
        C09471 c09471;
        Throwable th;
        Closeable closeable;
        String str2;
        Function3<GatedFile, String, Continuation<? super SharedFile>, Object> function3;
        AndroidSandbox androidSandbox;
        Object obj;
        Pair pair;
        Object objWithContext;
        GatedFile gatedFile;
        long size;
        long j;
        Object objInvoke;
        Closeable closeable2;
        if (continuation instanceof C09471) {
            c09471 = (C09471) continuation;
            if ((c09471.label & Integer.MIN_VALUE) != 0) {
                c09471.label -= Integer.MIN_VALUE;
            } else {
                c09471 = new C09471(continuation);
            }
        } else {
            c09471 = new C09471(continuation);
        }
        C09471 c09472 = c09471;
        Object obj2 = c09472.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c09472.label) {
                case 0:
                    ResultKt.throwOnFailure(obj2);
                    Function3<GatedFile, String, Continuation<? super SharedFile>, Object> function4 = this.exporter;
                    if (function4 == null) {
                        throw new SandboxError("share_unavailable", "Saving files to Downloads is not available in this version.", false, 4, null);
                    }
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    C09482 c09482 = new C09482(file, null);
                    c09472.L$0 = this;
                    c09472.L$1 = str;
                    c09472.L$2 = function4;
                    c09472.label = 1;
                    Object objWithContext2 = BuildersKt.withContext(io2, c09482, c09472);
                    if (objWithContext2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str2 = str;
                    function3 = function4;
                    androidSandbox = this;
                    obj = objWithContext2;
                    pair = (Pair) obj;
                    if (pair != null) {
                        throw new SandboxError(WorkspaceFileGate.OUTSIDE, "Only files inside /workspace can be shared.", true);
                    }
                    File file2 = (File) pair.component1();
                    String str3 = (String) pair.component2();
                    CoroutineDispatcher io3 = Dispatchers.getIO();
                    AndroidSandbox$share$opened$1 androidSandbox$share$opened$1 = new AndroidSandbox$share$opened$1(androidSandbox, file2, str3, null);
                    c09472.L$0 = androidSandbox;
                    c09472.L$1 = str2;
                    c09472.L$2 = function3;
                    c09472.label = 2;
                    objWithContext = BuildersKt.withContext(io3, androidSandbox$share$opened$1, c09472);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    gatedFile = (GatedFile) objWithContext;
                    try {
                        GatedFile gatedFile2 = gatedFile;
                        size = gatedFile2.getSize();
                        androidSandbox.quota.reserve(size);
                        try {
                            c09472.L$0 = androidSandbox;
                            c09472.L$1 = gatedFile;
                            c09472.L$2 = null;
                            c09472.J$0 = size;
                            c09472.label = 3;
                            objInvoke = function3.invoke(gatedFile2, str2, c09472);
                            if (objInvoke == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            closeable2 = gatedFile;
                            j = size;
                            SharedFile sharedFile = (SharedFile) objInvoke;
                            androidSandbox.quota.settle(j, sharedFile.getSize());
                            androidSandbox.onShared.invoke(sharedFile);
                            String savedAs = sharedFile.getSavedAs();
                            CloseableKt.closeFinally(closeable2, null);
                            return savedAs;
                        } catch (Throwable th2) {
                            th = th2;
                            j = size;
                            androidSandbox.quota.release(j);
                            throw androidSandbox.mapExportError(th);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        closeable = gatedFile;
                        try {
                            throw th;
                        } catch (Throwable th4) {
                            CloseableKt.closeFinally(closeable, th);
                            throw th4;
                        }
                    }
                case 1:
                    function3 = (Function3) c09472.L$2;
                    str2 = (String) c09472.L$1;
                    AndroidSandbox androidSandbox2 = (AndroidSandbox) c09472.L$0;
                    ResultKt.throwOnFailure(obj2);
                    androidSandbox = androidSandbox2;
                    obj = obj2;
                    pair = (Pair) obj;
                    if (pair != null) {
                        throw new SandboxError(WorkspaceFileGate.OUTSIDE, "Only files inside /workspace can be shared.", true);
                    }
                    File file3 = (File) pair.component1();
                    String str4 = (String) pair.component2();
                    CoroutineDispatcher io4 = Dispatchers.getIO();
                    AndroidSandbox$share$opened$1 androidSandbox$share$opened$2 = new AndroidSandbox$share$opened$1(androidSandbox, file3, str4, null);
                    c09472.L$0 = androidSandbox;
                    c09472.L$1 = str2;
                    c09472.L$2 = function3;
                    c09472.label = 2;
                    objWithContext = BuildersKt.withContext(io4, androidSandbox$share$opened$2, c09472);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    gatedFile = (GatedFile) objWithContext;
                    GatedFile gatedFile3 = gatedFile;
                    size = gatedFile3.getSize();
                    androidSandbox.quota.reserve(size);
                    c09472.L$0 = androidSandbox;
                    c09472.L$1 = gatedFile;
                    c09472.L$2 = null;
                    c09472.J$0 = size;
                    c09472.label = 3;
                    objInvoke = function3.invoke(gatedFile3, str2, c09472);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    closeable2 = gatedFile;
                    j = size;
                    SharedFile sharedFile2 = (SharedFile) objInvoke;
                    androidSandbox.quota.settle(j, sharedFile2.getSize());
                    androidSandbox.onShared.invoke(sharedFile2);
                    String savedAs2 = sharedFile2.getSavedAs();
                    CloseableKt.closeFinally(closeable2, null);
                    return savedAs2;
                case 2:
                    function3 = (Function3) c09472.L$2;
                    String str5 = (String) c09472.L$1;
                    AndroidSandbox androidSandbox3 = (AndroidSandbox) c09472.L$0;
                    ResultKt.throwOnFailure(obj2);
                    androidSandbox = androidSandbox3;
                    str2 = str5;
                    objWithContext = obj2;
                    gatedFile = (GatedFile) objWithContext;
                    GatedFile gatedFile4 = gatedFile;
                    size = gatedFile4.getSize();
                    androidSandbox.quota.reserve(size);
                    c09472.L$0 = androidSandbox;
                    c09472.L$1 = gatedFile;
                    c09472.L$2 = null;
                    c09472.J$0 = size;
                    c09472.label = 3;
                    objInvoke = function3.invoke(gatedFile4, str2, c09472);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    closeable2 = gatedFile;
                    j = size;
                    SharedFile sharedFile3 = (SharedFile) objInvoke;
                    androidSandbox.quota.settle(j, sharedFile3.getSize());
                    androidSandbox.onShared.invoke(sharedFile3);
                    String savedAs3 = sharedFile3.getSavedAs();
                    CloseableKt.closeFinally(closeable2, null);
                    return savedAs3;
                case 3:
                    j = c09472.J$0;
                    Closeable closeable3 = (Closeable) c09472.L$1;
                    androidSandbox = (AndroidSandbox) c09472.L$0;
                    try {
                        ResultKt.throwOnFailure(obj2);
                        objInvoke = obj2;
                        closeable2 = closeable3;
                        SharedFile sharedFile4 = (SharedFile) objInvoke;
                        androidSandbox.quota.settle(j, sharedFile4.getSize());
                        androidSandbox.onShared.invoke(sharedFile4);
                        String savedAs4 = sharedFile4.getSavedAs();
                        CloseableKt.closeFinally(closeable2, null);
                        return savedAs4;
                    } catch (Throwable th5) {
                        th = th5;
                        androidSandbox.quota.release(j);
                        throw androidSandbox.mapExportError(th);
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th6) {
            th = th6;
            closeable = 1;
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.sandbox.AndroidSandbox$share$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSandbox.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Ljava/io/File;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.sandbox.AndroidSandbox$share$2", f = "AndroidSandbox.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C09482 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends File, ? extends String>>, Object> {
        final /* synthetic */ File $file;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09482(File file, Continuation<? super C09482> continuation) {
            super(2, continuation);
            this.$file = file;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidSandbox.this.new C09482(this.$file, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends File, ? extends String>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Pair<? extends File, String>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<? extends File, String>> continuation) {
            return ((C09482) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return AndroidSandbox.this.workspaceOf(this.$file);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    private final Throwable mapExportError(Throwable e) {
        if (!(e instanceof CancellationException) && !(e instanceof SandboxError)) {
            if (e instanceof FileTooLarge) {
                return new SandboxError(UploadStaging.FILE_TOO_LARGE, "At most 100 MB can be shared.", true);
            }
            if (e instanceof Exception) {
                Log.w("AndroidSandbox", "export to Downloads failed", e);
                return new SandboxError("share_failed", "Saving to Downloads failed.", true);
            }
        }
        return e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<File, String> workspaceOf(File file) throws IOException {
        File work = this.dirs.getWork().getCanonicalFile();
        File canonicalFile = file.getCanonicalFile();
        Intrinsics.checkNotNullExpressionValue(canonicalFile, "getCanonicalFile(...)");
        Intrinsics.checkNotNull(work);
        String rel = FilesKt.toRelativeString(canonicalFile, work);
        boolean z = false;
        if (!StringsKt.startsWith$default(rel, "..", false, 2, (Object) null)) {
            if ((rel.length() > 0) && !new File(rel).isAbsolute()) {
                z = true;
            }
        }
        if (!z) {
            rel = null;
        }
        if (rel == null) {
            return null;
        }
        String first = StringsKt.substringBefore$default(rel, File.separatorChar, (String) null, 2, (Object) null);
        if (Intrinsics.areEqual(first, rel)) {
            return null;
        }
        return TuplesKt.to(new File(work, first), StringsKt.replace$default(StringsKt.substringAfter$default(rel, File.separatorChar, (String) null, 2, (Object) null), File.separatorChar, IOUtils.DIR_SEPARATOR_UNIX, false, 4, (Object) null));
    }

    @Override // com.mibot.core.cap.sandbox.SandboxPort
    public long freeBytes() {
        File it = this.dirs.getRoot();
        if (!it.exists()) {
            it = null;
        }
        if (it == null && (it = this.dirs.getRoot().getParentFile()) == null) {
            return 0L;
        }
        return it.getUsableSpace();
    }

    @Override // com.mibot.core.cap.sandbox.SandboxPort
    public long workspaceBytes(String workspace) throws IOException {
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        long now = System.currentTimeMillis();
        SizeEntry it = this.sizes.get(workspace);
        if (it != null) {
            if (!(now - it.getAt() < 60000)) {
                it = null;
            }
            if (it != null) {
                return it.getBytes();
            }
        }
        Companion companion = INSTANCE;
        Path path = this.dirs.workspace(workspace).toPath();
        Intrinsics.checkNotNullExpressionValue(path, "toPath(...)");
        long bytes = companion.treeBytes$app_githubDebug(path);
        this.sizes.put(workspace, new SizeEntry(bytes, now));
        return bytes;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0105 A[Catch: all -> 0x0130, LOOP:1: B:23:0x0090->B:46:0x0105, LOOP_END, TryCatch #0 {, blocks: (B:4:0x0007, B:5:0x003a, B:7:0x0040, B:9:0x005a, B:11:0x0060, B:13:0x0069, B:16:0x0071, B:18:0x0077, B:20:0x0087, B:22:0x008d, B:25:0x0094, B:27:0x00b1, B:30:0x00d3, B:44:0x00f9, B:46:0x0105, B:47:0x010b, B:48:0x0127, B:38:0x00f1, B:39:0x00f4, B:49:0x0128, B:50:0x012f), top: B:54:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x010b A[SYNTHETIC] */
    @Override // com.mibot.core.cap.sandbox.SandboxPort
    public synchronized String saveOutput(String workspace, String text) {
        String rel;
        List<String> groupValues;
        String str;
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(text, "text");
        File $this$saveOutput_u24lambda_u2426 = this.dirs.workspace(workspace);
        $this$saveOutput_u24lambda_u2426.mkdirs();
        Iterable $this$mapNotNull$iv = getFiles().list($this$saveOutput_u24lambda_u2426, ".mika");
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            String it = (String) element$iv$iv$iv;
            MatchResult matchResultMatchEntire = OUT_NAME.matchEntire(it);
            Integer intOrNull = (matchResultMatchEntire == null || (groupValues = matchResultMatchEntire.getGroupValues()) == null || (str = groupValues.get(1)) == null) ? null : StringsKt.toIntOrNull(str);
            if (intOrNull != null) {
                destination$iv$iv.add(intOrNull);
            }
        }
        Integer num = (Integer) CollectionsKt.maxOrNull(destination$iv$iv);
        int next = (num != null ? num.intValue() : 0) + 1;
        for (int i = 0; i < 100; i++) {
            rel = ".mika/out-" + next + ".txt";
            try {
                try {
                    GatedFile gatedFileCreateNew = getFiles().createNew($this$saveOutput_u24lambda_u2426, rel, ".mika");
                    try {
                        GatedFile it2 = gatedFileCreateNew;
                        byte[] bytes = text.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        it2.write(bytes);
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(gatedFileCreateNew, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(gatedFileCreateNew, th);
                            throw th2;
                        }
                    }
                } catch (SandboxError e) {
                    e = e;
                    if (Intrinsics.areEqual(e.getCode(), WorkspaceFileGate.FILE_EXISTS)) {
                        throw new IOException("cannot save output: " + e.getCode());
                    }
                    next++;
                }
            } catch (SandboxError e2) {
                e = e2;
                if (Intrinsics.areEqual(e.getCode(), WorkspaceFileGate.FILE_EXISTS)) {
                    throw new IOException("cannot save output: " + e.getCode());
                }
                next++;
            }
        }
        throw new IOException("cannot save output: too many files");
        return WebLimitsKt.WORKSPACE_PREFIX + rel;
    }

    @Override // com.mibot.core.cap.sandbox.SandboxPort
    public List<ScriptEntry> scriptManifest(String skillPath) {
        Intrinsics.checkNotNullParameter(skillPath, "skillPath");
        byte[] bytes = this.skillFiles.invoke().get(skillPath + "/scripts/manifest.json");
        return bytes == null ? CollectionsKt.emptyList() : ScriptManifest.INSTANCE.parse(new String(bytes, Charsets.UTF_8));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.cap.sandbox.SandboxPort
    public Object prepare(Continuation<? super Unit> continuation) {
        C09451 c09451;
        if (continuation instanceof C09451) {
            c09451 = (C09451) continuation;
            if ((c09451.label & Integer.MIN_VALUE) != 0) {
                c09451.label -= Integer.MIN_VALUE;
            } else {
                c09451 = new C09451(continuation);
            }
        } else {
            c09451 = new C09451(continuation);
        }
        Object $result = c09451.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c09451.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Function1<Continuation<? super Unit>, Object> function1 = this.sync;
                    c09451.label = 1;
                    if (function1.invoke(c09451) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            Log.w("AndroidSandbox", "skill sync failed", e2);
        }
        return Unit.INSTANCE;
    }

    private final byte[] getBundledClient() {
        return (byte[]) this.bundledClient.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void syncClientScript() throws SandboxError {
        Object objM13175constructorimpl;
        byte[] expected = getBundledClient();
        if (expected == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidSandbox $this$syncClientScript_u24lambda_u2431 = this;
            GatedFile gatedFileOpenRead$default = WorkspaceFileGate.openRead$default($this$syncClientScript_u24lambda_u2431.dirs.getGate(), $this$syncClientScript_u24lambda_u2431.dirs.getRootfs(), "usr/local/bin/mika", null, 4, null);
            try {
                GatedFile it = gatedFileOpenRead$default;
                boolean z = it.getSize() == ((long) expected.length) && Arrays.equals(it.read(0L, expected.length), expected);
                CloseableKt.closeFinally(gatedFileOpenRead$default, null);
                objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(z));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(gatedFileOpenRead$default, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        boolean matches = ((Boolean) objM13175constructorimpl).booleanValue();
        if (matches && new File(this.dirs.getRootfs(), "usr/local/bin/mika").canExecute()) {
            return;
        }
        this.dirs.getGate().replace(this.dirs.getRootfs(), "usr/local/bin/mika", expected, UnixStat.DEFAULT_DIR_PERM);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00df A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.cap.sandbox.SandboxPort
    public Object verifyScript(String skillPath, String file, Continuation<? super Boolean> continuation) {
        C09491 c09491;
        AndroidSandbox androidSandbox;
        Object objWithContext;
        String rel;
        byte[] expected;
        Object objWithContext2;
        if (continuation instanceof C09491) {
            c09491 = (C09491) continuation;
            if ((c09491.label & Integer.MIN_VALUE) != 0) {
                c09491.label -= Integer.MIN_VALUE;
            } else {
                c09491 = new C09491(continuation);
            }
        } else {
            c09491 = new C09491(continuation);
        }
        Object $result = c09491.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09491.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                androidSandbox = this;
                String skillPath2 = skillPath + "/" + file;
                byte[] expected2 = androidSandbox.skillFiles.invoke().get(skillPath2);
                if (expected2 == null) {
                    return Boxing.boxBoolean(false);
                }
                CoroutineDispatcher io2 = Dispatchers.getIO();
                C09502 c09502 = androidSandbox.new C09502(skillPath2, expected2, null);
                c09491.L$0 = androidSandbox;
                c09491.L$1 = skillPath2;
                c09491.L$2 = expected2;
                c09491.label = 1;
                objWithContext = BuildersKt.withContext(io2, c09502, c09491);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                rel = skillPath2;
                expected = expected2;
                if (((Boolean) objWithContext).booleanValue()) {
                    return Boxing.boxBoolean(true);
                }
                c09491.L$0 = androidSandbox;
                c09491.L$1 = rel;
                c09491.L$2 = expected;
                c09491.label = 2;
                if (androidSandbox.prepare(c09491) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                CoroutineDispatcher io3 = Dispatchers.getIO();
                AnonymousClass3 anonymousClass3 = androidSandbox.new AnonymousClass3(rel, expected, null);
                c09491.L$0 = null;
                c09491.L$1 = null;
                c09491.L$2 = null;
                c09491.label = 3;
                objWithContext2 = BuildersKt.withContext(io3, anonymousClass3, c09491);
                if (objWithContext2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objWithContext2;
            case 1:
                expected = (byte[]) c09491.L$2;
                rel = (String) c09491.L$1;
                androidSandbox = (AndroidSandbox) c09491.L$0;
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                if (((Boolean) objWithContext).booleanValue()) {
                    return Boxing.boxBoolean(true);
                }
                c09491.L$0 = androidSandbox;
                c09491.L$1 = rel;
                c09491.L$2 = expected;
                c09491.label = 2;
                if (androidSandbox.prepare(c09491) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                CoroutineDispatcher io4 = Dispatchers.getIO();
                AnonymousClass3 anonymousClass4 = androidSandbox.new AnonymousClass3(rel, expected, null);
                c09491.L$0 = null;
                c09491.L$1 = null;
                c09491.L$2 = null;
                c09491.label = 3;
                objWithContext2 = BuildersKt.withContext(io4, anonymousClass4, c09491);
                if (objWithContext2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objWithContext2;
            case 2:
                expected = (byte[]) c09491.L$2;
                rel = (String) c09491.L$1;
                androidSandbox = (AndroidSandbox) c09491.L$0;
                ResultKt.throwOnFailure($result);
                CoroutineDispatcher io5 = Dispatchers.getIO();
                AnonymousClass3 anonymousClass5 = androidSandbox.new AnonymousClass3(rel, expected, null);
                c09491.L$0 = null;
                c09491.L$1 = null;
                c09491.L$2 = null;
                c09491.label = 3;
                objWithContext2 = BuildersKt.withContext(io5, anonymousClass5, c09491);
                if (objWithContext2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objWithContext2;
            case 3:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.sandbox.AndroidSandbox$verifyScript$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSandbox.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.sandbox.AndroidSandbox$verifyScript$2", f = "AndroidSandbox.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C09502 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ byte[] $expected;
        final /* synthetic */ String $rel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09502(String str, byte[] bArr, Continuation<? super C09502> continuation) {
            super(2, continuation);
            this.$rel = str;
            this.$expected = bArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidSandbox.this.new C09502(this.$rel, this.$expected, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C09502) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean(SkillsSync.INSTANCE.matches$app_githubDebug(AndroidSandbox.this.dirs, this.$rel, this.$expected));
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.sandbox.AndroidSandbox$verifyScript$3, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidSandbox.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.sandbox.AndroidSandbox$verifyScript$3", f = "AndroidSandbox.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ byte[] $expected;
        final /* synthetic */ String $rel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(String str, byte[] bArr, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$rel = str;
            this.$expected = bArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidSandbox.this.new AnonymousClass3(this.$rel, this.$expected, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean(SkillsSync.INSTANCE.matches$app_githubDebug(AndroidSandbox.this.dirs, this.$rel, this.$expected));
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SandboxBridge bridgeFor(String workspace, final boolean network, Function1<? super String, Unit> onProgress, PhoneCommandHandler phone) {
        return new SandboxBridge(onProgress, new C09431(workspace, null), new Function0() { // from class: com.mibot.cap.sandbox.AndroidSandbox$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidSandbox.bridgeFor$lambda$33(this.f$0, network);
            }
        }, phone != null ? new AndroidSandbox$bridgeFor$3$1(phone, null) : null);
    }

    /* JADX INFO: renamed from: com.mibot.cap.sandbox.AndroidSandbox$bridgeFor$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSandbox.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "", "path", HintConstants.AUTOFILL_HINT_NAME}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.sandbox.AndroidSandbox$bridgeFor$1", f = "AndroidSandbox.kt", i = {}, l = {387, 388}, m = "invokeSuspend", n = {}, s = {})
    static final class C09431 extends SuspendLambda implements Function3<String, String, Continuation<? super String>, Object> {
        final /* synthetic */ String $workspace;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09431(String str, Continuation<? super C09431> continuation) {
            super(3, continuation);
            this.$workspace = str;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(String str, String str2, Continuation<? super String> continuation) {
            C09431 c09431 = AndroidSandbox.this.new C09431(this.$workspace, continuation);
            c09431.L$0 = str;
            c09431.L$1 = str2;
            return c09431.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.mibot.cap.sandbox.AndroidSandbox$bridgeFor$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: AndroidSandbox.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Ljava/io/File;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.sandbox.AndroidSandbox$bridgeFor$1$1", f = "AndroidSandbox.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01611 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends File, ? extends String>>, Object> {
            final /* synthetic */ String $name;
            final /* synthetic */ String $path;
            final /* synthetic */ String $workspace;
            int label;
            final /* synthetic */ AndroidSandbox this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01611(AndroidSandbox androidSandbox, String str, String str2, String str3, Continuation<? super C01611> continuation) {
                super(2, continuation);
                this.this$0 = androidSandbox;
                this.$workspace = str;
                this.$path = str2;
                this.$name = str3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01611(this.this$0, this.$workspace, this.$path, this.$name, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends File, ? extends String>> continuation) {
                return invoke2(coroutineScope, (Continuation<? super Pair<? extends File, String>>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<? extends File, String>> continuation) {
                return ((C01611) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        return ShareRules.INSTANCE.check(this.this$0, this.$workspace, this.$path, this.$name);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws SandboxError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    String path = (String) this.L$0;
                    String name = (String) this.L$1;
                    this.L$0 = null;
                    this.label = 1;
                    Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C01611(AndroidSandbox.this, this.$workspace, path, name, null), this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objWithContext;
                    break;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Pair pair = (Pair) $result;
            File f = (File) pair.component1();
            String n = (String) pair.component2();
            this.label = 2;
            Object objShare = AndroidSandbox.this.share(f, n, this);
            if (objShare == coroutine_suspended) {
                return coroutine_suspended;
            }
            return objShare;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JsonObject bridgeFor$lambda$33(AndroidSandbox this$0, boolean $network) {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "version", this$0.version);
        JsonElementBuildersKt.put(builder$iv, Routes.NETWORK, Boolean.valueOf($network));
        JsonElementBuildersKt.put(builder$iv, "workspace", SandboxPaths.WORKSPACE);
        return builder$iv.build();
    }

    public final boolean launcherTimedOut$app_githubDebug(int exitCode, long durationMs, int timeoutSec) {
        return exitCode == 124 && durationMs >= (((long) timeoutSec) * 1000) - 500;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<String> standIns() {
        String[] list = this.dirs.getProcStandIns().list();
        List<String> listSorted = list != null ? ArraysKt.sorted(list) : null;
        return listSorted == null ? CollectionsKt.emptyList() : listSorted;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void writeResolvConf() throws SandboxError {
        Object objM13175constructorimpl;
        Function0<List<String>> function0 = this.dnsServers;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(function0.invoke());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        List<String> listEmptyList = (List) objM13175constructorimpl;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<String> fallback_dns = listEmptyList;
        if (fallback_dns.isEmpty()) {
            fallback_dns = AndroidSandboxKt.getFALLBACK_DNS();
        }
        WorkspaceFileGate files = getFiles();
        File rootfs = this.dirs.getRootfs();
        byte[] bytes = CollectionsKt.joinToString$default(fallback_dns, "", null, null, 0, null, new Function1() { // from class: com.mibot.cap.sandbox.AndroidSandbox$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AndroidSandbox.writeResolvConf$lambda$36((String) obj);
            }
        }, 30, null).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        WorkspaceFileGate.replace$default(files, rootfs, "etc/resolv.conf", bytes, 0, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence writeResolvConf$lambda$36(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "nameserver " + it + StringUtils.LF;
    }

    /* JADX INFO: compiled from: AndroidSandbox.kt */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b2\u0006\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\fJ\u0015\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0011JP\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00162\u0006\u0010\u0017\u001a\u00020\u000e2\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019H\u0080@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/mibot/cap/sandbox/AndroidSandbox$Companion;", "", "<init>", "()V", "OUT_NAME", "Lkotlin/text/Regex;", "versionOf", "", "context", "Landroid/content/Context;", "dns", "", "dns$app_githubDebug", "treeBytes", "", "root", "Ljava/nio/file/Path;", "treeBytes$app_githubDebug", "launch", "Lcom/mibot/cap/sandbox/ProcOutcome;", "cmd", "env", "", "limitMs", RootControl.KEY_START, "Lkotlin/Function1;", "Ljava/lang/ProcessBuilder;", "Ljava/lang/Process;", "launch$app_githubDebug", "(Ljava/util/List;Ljava/util/Map;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "abandon", "", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String versionOf(Context context) {
            Object objM13175constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                objM13175constructorimpl = Result.m13175constructorimpl(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            String str = (String) objM13175constructorimpl;
            return str == null ? "" : str;
        }

        public final List<String> dns$app_githubDebug(Context context) {
            Network activeNetwork;
            LinkProperties lp;
            Intrinsics.checkNotNullParameter(context, "context");
            ConnectivityManager cm = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
            if (cm != null && (activeNetwork = cm.getActiveNetwork()) != null && (lp = cm.getLinkProperties(activeNetwork)) != null) {
                Iterable dnsServers = lp.getDnsServers();
                Intrinsics.checkNotNullExpressionValue(dnsServers, "getDnsServers(...)");
                Iterable $this$mapNotNull$iv = dnsServers;
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                    InetAddress it = (InetAddress) element$iv$iv$iv;
                    String hostAddress = it.getHostAddress();
                    if (hostAddress != null) {
                        destination$iv$iv.add(hostAddress);
                    }
                }
                return (List) destination$iv$iv;
            }
            return CollectionsKt.emptyList();
        }

        public final long treeBytes$app_githubDebug(Path root) throws IOException {
            Intrinsics.checkNotNullParameter(root, "root");
            if (!Files.isDirectory(root, LinkOption.NOFOLLOW_LINKS)) {
                return 0L;
            }
            final Ref.LongRef total = new Ref.LongRef();
            Files.walkFileTree(root, new SimpleFileVisitor<Path>() { // from class: com.mibot.cap.sandbox.AndroidSandbox$Companion$treeBytes$1
                @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
                public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) {
                    Intrinsics.checkNotNullParameter(file, "file");
                    Intrinsics.checkNotNullParameter(attrs, "attrs");
                    if (attrs.isRegularFile()) {
                        total.element += attrs.size();
                    }
                    return FileVisitResult.CONTINUE;
                }

                @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
                public FileVisitResult visitFileFailed(Path file, IOException exc) {
                    Intrinsics.checkNotNullParameter(file, "file");
                    Intrinsics.checkNotNullParameter(exc, "exc");
                    return FileVisitResult.CONTINUE;
                }
            });
            return total.element;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object launch$app_githubDebug$default(Companion companion, List list, Map map, long j, Function1 function1, Continuation continuation, int i, Object obj) {
            Function1 function2;
            if ((i & 8) == 0) {
                function2 = function1;
            } else {
                function2 = AndroidSandbox$Companion$launch$2.INSTANCE;
            }
            return companion.launch$app_githubDebug(list, map, j, function2, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:34:0x0133 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:35:0x0134  */
        /* JADX WARN: Code duplicated, block: B:38:0x013e A[Catch: CancellationException -> 0x0085, TryCatch #2 {CancellationException -> 0x0085, blocks: (B:13:0x004a, B:47:0x0190, B:53:0x01b3, B:57:0x01d2, B:52:0x01aa, B:16:0x0065, B:43:0x0165, B:19:0x007f, B:36:0x0136, B:38:0x013e, B:39:0x0141, B:32:0x0107, B:49:0x0196), top: B:66:0x0029, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:41:0x0161 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:42:0x0162  */
        /* JADX WARN: Code duplicated, block: B:45:0x018d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:46:0x018e  */
        /* JADX WARN: Code duplicated, block: B:55:0x01cd  */
        /* JADX WARN: Code duplicated, block: B:56:0x01d0  */
        /* JADX WARN: Code duplicated, block: B:68:0x0196 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10 */
        /* JADX WARN: Type inference failed for: r10v15 */
        /* JADX WARN: Type inference failed for: r10v2 */
        /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r11v1 */
        /* JADX WARN: Type inference failed for: r11v10 */
        /* JADX WARN: Type inference failed for: r11v11 */
        /* JADX WARN: Type inference failed for: r11v12 */
        /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r11v7, types: [com.mibot.cap.sandbox.OutputCollector] */
        /* JADX WARN: Type inference failed for: r12v10, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r12v13, types: [java.lang.Process] */
        /* JADX WARN: Type inference failed for: r12v16 */
        /* JADX WARN: Type inference failed for: r12v17 */
        /* JADX WARN: Type inference failed for: r12v18 */
        /* JADX WARN: Type inference failed for: r12v19 */
        /* JADX WARN: Type inference failed for: r12v20 */
        /* JADX WARN: Type inference failed for: r12v21 */
        /* JADX WARN: Type inference failed for: r12v4, types: [com.mibot.cap.sandbox.AndroidSandbox$Companion, java.lang.Object, java.lang.Process] */
        /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.Object, java.lang.Process] */
        /* JADX WARN: Type inference failed for: r13v14, types: [com.mibot.cap.sandbox.AndroidSandbox$Companion] */
        /* JADX WARN: Type inference failed for: r13v17 */
        /* JADX WARN: Type inference failed for: r13v18 */
        /* JADX WARN: Type inference failed for: r5v0, types: [int] */
        /* JADX WARN: Type inference failed for: r5v1, types: [kotlin.jvm.internal.Ref$ObjectRef] */
        /* JADX WARN: Type inference failed for: r5v5, types: [com.mibot.cap.sandbox.OutputCollector, java.lang.Object] */
        public final Object launch$app_githubDebug(List<String> list, Map<String, String> map, long j, Function1<? super ProcessBuilder, ? extends Process> function1, Continuation<? super ProcOutcome> continuation) throws IOException {
            AndroidSandbox$Companion$launch$1 androidSandbox$Companion$launch$1;
            final long j2;
            long jNanoTime;
            Ref.ObjectRef objectRef;
            Companion companion;
            final ?? r12;
            Thread thread;
            Object objRunInterruptible;
            ?? r10;
            Thread thread2;
            Companion companion2;
            final ?? r13;
            boolean zBooleanValue;
            Object objRunInterruptible2;
            ?? r11;
            final Thread thread3;
            boolean z;
            Companion companion3;
            ?? r14;
            int iIntValue;
            CoroutineDispatcher io2;
            Function0 function0;
            int i;
            ?? r15;
            ?? r16;
            ?? r17;
            boolean z2;
            if (continuation instanceof AndroidSandbox$Companion$launch$1) {
                androidSandbox$Companion$launch$1 = (AndroidSandbox$Companion$launch$1) continuation;
                if ((androidSandbox$Companion$launch$1.label & Integer.MIN_VALUE) != 0) {
                    androidSandbox$Companion$launch$1.label -= Integer.MIN_VALUE;
                } else {
                    androidSandbox$Companion$launch$1 = new AndroidSandbox$Companion$launch$1(this, continuation);
                }
            } else {
                androidSandbox$Companion$launch$1 = new AndroidSandbox$Companion$launch$1(this, continuation);
            }
            AndroidSandbox$Companion$launch$1 androidSandbox$Companion$launch$2 = androidSandbox$Companion$launch$1;
            Object obj = androidSandbox$Companion$launch$2.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            final ?? outputCollector = androidSandbox$Companion$launch$2.label;
            try {
                try {
                    switch (outputCollector) {
                        case 0:
                            ResultKt.throwOnFailure(obj);
                            j2 = j;
                            jNanoTime = System.nanoTime();
                            objectRef = new Ref.ObjectRef();
                            CoroutineContext coroutineContextPlus = AndroidSandboxKt.launcherThread.plus(NonCancellable.INSTANCE);
                            AndroidSandbox$Companion$launch$3 androidSandbox$Companion$launch$3 = new AndroidSandbox$Companion$launch$3(objectRef, function1, list, map, null);
                            androidSandbox$Companion$launch$2.L$0 = this;
                            androidSandbox$Companion$launch$2.L$1 = objectRef;
                            androidSandbox$Companion$launch$2.J$0 = j2;
                            androidSandbox$Companion$launch$2.J$1 = jNanoTime;
                            androidSandbox$Companion$launch$2.label = 1;
                            if (BuildersKt.withContext(coroutineContextPlus, androidSandbox$Companion$launch$3, androidSandbox$Companion$launch$2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            companion = this;
                            Object obj2 = objectRef.element;
                            Intrinsics.checkNotNull(obj2);
                            r12 = (Process) obj2;
                            outputCollector = new OutputCollector(0, 1, null);
                            thread = ThreadsKt.thread((21 & 1) != 0, (21 & 2) != 0 ? false : true, (21 & 4) != 0 ? null : null, (21 & 8) != 0 ? null : "mika-sandbox-output", (21 & 16) != 0 ? -1 : 0, new Function0() { // from class: com.mibot.cap.sandbox.AndroidSandbox$Companion$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return AndroidSandbox.Companion.launch$lambda$4(r12, outputCollector);
                                }
                            });
                            JobKt.ensureActive(androidSandbox$Companion$launch$2.get$context());
                            r12.getOutputStream().close();
                            CoroutineDispatcher io3 = Dispatchers.getIO();
                            Function0 function2 = new Function0() { // from class: com.mibot.cap.sandbox.AndroidSandbox$Companion$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Boolean.valueOf(AndroidSandbox.Companion.launch$lambda$5(r12, j2));
                                }
                            };
                            androidSandbox$Companion$launch$2.L$0 = companion;
                            androidSandbox$Companion$launch$2.L$1 = r12;
                            androidSandbox$Companion$launch$2.L$2 = outputCollector;
                            androidSandbox$Companion$launch$2.L$3 = thread;
                            androidSandbox$Companion$launch$2.J$0 = jNanoTime;
                            androidSandbox$Companion$launch$2.label = 2;
                            objRunInterruptible = InterruptibleKt.runInterruptible(io3, function2, androidSandbox$Companion$launch$2);
                            if (objRunInterruptible == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            r10 = outputCollector;
                            thread2 = thread;
                            r13 = r12;
                            companion2 = companion;
                            zBooleanValue = ((Boolean) objRunInterruptible).booleanValue();
                            if (!zBooleanValue) {
                                r13.destroyForcibly();
                            }
                            CoroutineDispatcher io4 = Dispatchers.getIO();
                            Function0 function3 = new Function0() { // from class: com.mibot.cap.sandbox.AndroidSandbox$Companion$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Integer.valueOf(r13.waitFor());
                                }
                            };
                            androidSandbox$Companion$launch$2.L$0 = companion2;
                            androidSandbox$Companion$launch$2.L$1 = r13;
                            androidSandbox$Companion$launch$2.L$2 = r10;
                            androidSandbox$Companion$launch$2.L$3 = thread2;
                            androidSandbox$Companion$launch$2.J$0 = jNanoTime;
                            androidSandbox$Companion$launch$2.Z$0 = zBooleanValue;
                            androidSandbox$Companion$launch$2.label = 3;
                            objRunInterruptible2 = InterruptibleKt.runInterruptible(io4, function3, androidSandbox$Companion$launch$2);
                            if (objRunInterruptible2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            r11 = r10;
                            thread3 = thread2;
                            z = zBooleanValue;
                            r14 = r13;
                            companion3 = companion2;
                            iIntValue = ((Number) objRunInterruptible2).intValue();
                            io2 = Dispatchers.getIO();
                            function0 = new Function0() { // from class: com.mibot.cap.sandbox.AndroidSandbox$Companion$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return AndroidSandbox.Companion.launch$lambda$7(thread3);
                                }
                            };
                            androidSandbox$Companion$launch$2.L$0 = companion3;
                            androidSandbox$Companion$launch$2.L$1 = r14;
                            androidSandbox$Companion$launch$2.L$2 = r11;
                            androidSandbox$Companion$launch$2.L$3 = thread3;
                            androidSandbox$Companion$launch$2.J$0 = jNanoTime;
                            androidSandbox$Companion$launch$2.Z$0 = z;
                            androidSandbox$Companion$launch$2.I$0 = iIntValue;
                            androidSandbox$Companion$launch$2.label = 4;
                            if (InterruptibleKt.runInterruptible(io2, function0, androidSandbox$Companion$launch$2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            i = iIntValue;
                            r17 = r11;
                            r16 = r14;
                            r15 = companion3;
                            if (thread3.isAlive()) {
                                try {
                                    Result.Companion companion4 = Result.INSTANCE;
                                    r16.getInputStream().close();
                                    Result.m13175constructorimpl(Unit.INSTANCE);
                                } catch (Throwable th) {
                                    Result.Companion companion5 = Result.INSTANCE;
                                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                                }
                                break;
                            }
                            Pair<byte[], Long> pairSnapshot = r17.snapshot();
                            byte[] bArrComponent1 = pairSnapshot.component1();
                            long jLongValue = pairSnapshot.component2().longValue();
                            if (z) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            return new ProcOutcome(i, bArrComponent1, jLongValue, z2, (System.nanoTime() - jNanoTime) / ((long) DurationKt.NANOS_IN_MILLIS));
                        case 1:
                            jNanoTime = androidSandbox$Companion$launch$2.J$1;
                            j2 = androidSandbox$Companion$launch$2.J$0;
                            objectRef = (Ref.ObjectRef) androidSandbox$Companion$launch$2.L$1;
                            Companion companion6 = (Companion) androidSandbox$Companion$launch$2.L$0;
                            ResultKt.throwOnFailure(obj);
                            companion = companion6;
                            Object obj3 = objectRef.element;
                            Intrinsics.checkNotNull(obj3);
                            r12 = (Process) obj3;
                            outputCollector = new OutputCollector(0, 1, null);
                            thread = ThreadsKt.thread((21 & 1) != 0, (21 & 2) != 0 ? false : true, (21 & 4) != 0 ? null : null, (21 & 8) != 0 ? null : "mika-sandbox-output", (21 & 16) != 0 ? -1 : 0, new Function0() { // from class: com.mibot.cap.sandbox.AndroidSandbox$Companion$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return AndroidSandbox.Companion.launch$lambda$4(r12, outputCollector);
                                }
                            });
                            JobKt.ensureActive(androidSandbox$Companion$launch$2.get$context());
                            r12.getOutputStream().close();
                            CoroutineDispatcher io5 = Dispatchers.getIO();
                            Function0 function4 = new Function0() { // from class: com.mibot.cap.sandbox.AndroidSandbox$Companion$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Boolean.valueOf(AndroidSandbox.Companion.launch$lambda$5(r12, j2));
                                }
                            };
                            androidSandbox$Companion$launch$2.L$0 = companion;
                            androidSandbox$Companion$launch$2.L$1 = r12;
                            androidSandbox$Companion$launch$2.L$2 = outputCollector;
                            androidSandbox$Companion$launch$2.L$3 = thread;
                            androidSandbox$Companion$launch$2.J$0 = jNanoTime;
                            androidSandbox$Companion$launch$2.label = 2;
                            objRunInterruptible = InterruptibleKt.runInterruptible(io5, function4, androidSandbox$Companion$launch$2);
                            if (objRunInterruptible == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            r10 = outputCollector;
                            thread2 = thread;
                            r13 = r12;
                            companion2 = companion;
                            zBooleanValue = ((Boolean) objRunInterruptible).booleanValue();
                            if (!zBooleanValue) {
                                r13.destroyForcibly();
                            }
                            CoroutineDispatcher io6 = Dispatchers.getIO();
                            Function0 function5 = new Function0() { // from class: com.mibot.cap.sandbox.AndroidSandbox$Companion$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Integer.valueOf(r13.waitFor());
                                }
                            };
                            androidSandbox$Companion$launch$2.L$0 = companion2;
                            androidSandbox$Companion$launch$2.L$1 = r13;
                            androidSandbox$Companion$launch$2.L$2 = r10;
                            androidSandbox$Companion$launch$2.L$3 = thread2;
                            androidSandbox$Companion$launch$2.J$0 = jNanoTime;
                            androidSandbox$Companion$launch$2.Z$0 = zBooleanValue;
                            androidSandbox$Companion$launch$2.label = 3;
                            objRunInterruptible2 = InterruptibleKt.runInterruptible(io6, function5, androidSandbox$Companion$launch$2);
                            if (objRunInterruptible2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            r11 = r10;
                            thread3 = thread2;
                            z = zBooleanValue;
                            r14 = r13;
                            companion3 = companion2;
                            iIntValue = ((Number) objRunInterruptible2).intValue();
                            io2 = Dispatchers.getIO();
                            function0 = new Function0() { // from class: com.mibot.cap.sandbox.AndroidSandbox$Companion$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return AndroidSandbox.Companion.launch$lambda$7(thread3);
                                }
                            };
                            androidSandbox$Companion$launch$2.L$0 = companion3;
                            androidSandbox$Companion$launch$2.L$1 = r14;
                            androidSandbox$Companion$launch$2.L$2 = r11;
                            androidSandbox$Companion$launch$2.L$3 = thread3;
                            androidSandbox$Companion$launch$2.J$0 = jNanoTime;
                            androidSandbox$Companion$launch$2.Z$0 = z;
                            androidSandbox$Companion$launch$2.I$0 = iIntValue;
                            androidSandbox$Companion$launch$2.label = 4;
                            if (InterruptibleKt.runInterruptible(io2, function0, androidSandbox$Companion$launch$2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            i = iIntValue;
                            r17 = r11;
                            r16 = r14;
                            r15 = companion3;
                            if (thread3.isAlive()) {
                                Result.Companion companion7 = Result.INSTANCE;
                                r16.getInputStream().close();
                                Result.m13175constructorimpl(Unit.INSTANCE);
                                break;
                            }
                            Pair<byte[], Long> pairSnapshot2 = r17.snapshot();
                            byte[] bArrComponent2 = pairSnapshot2.component1();
                            long jLongValue2 = pairSnapshot2.component2().longValue();
                            if (z) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            return new ProcOutcome(i, bArrComponent2, jLongValue2, z2, (System.nanoTime() - jNanoTime) / ((long) DurationKt.NANOS_IN_MILLIS));
                        case 2:
                            jNanoTime = androidSandbox$Companion$launch$2.J$0;
                            thread2 = (Thread) androidSandbox$Companion$launch$2.L$3;
                            OutputCollector outputCollector2 = (OutputCollector) androidSandbox$Companion$launch$2.L$2;
                            Process process = (Process) androidSandbox$Companion$launch$2.L$1;
                            Companion companion8 = (Companion) androidSandbox$Companion$launch$2.L$0;
                            ResultKt.throwOnFailure(obj);
                            objRunInterruptible = obj;
                            r10 = outputCollector2;
                            r13 = process;
                            companion2 = companion8;
                            zBooleanValue = ((Boolean) objRunInterruptible).booleanValue();
                            if (!zBooleanValue) {
                                r13.destroyForcibly();
                            }
                            CoroutineDispatcher io7 = Dispatchers.getIO();
                            Function0 function6 = new Function0() { // from class: com.mibot.cap.sandbox.AndroidSandbox$Companion$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Integer.valueOf(r13.waitFor());
                                }
                            };
                            androidSandbox$Companion$launch$2.L$0 = companion2;
                            androidSandbox$Companion$launch$2.L$1 = r13;
                            androidSandbox$Companion$launch$2.L$2 = r10;
                            androidSandbox$Companion$launch$2.L$3 = thread2;
                            androidSandbox$Companion$launch$2.J$0 = jNanoTime;
                            androidSandbox$Companion$launch$2.Z$0 = zBooleanValue;
                            androidSandbox$Companion$launch$2.label = 3;
                            objRunInterruptible2 = InterruptibleKt.runInterruptible(io7, function6, androidSandbox$Companion$launch$2);
                            if (objRunInterruptible2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            r11 = r10;
                            thread3 = thread2;
                            z = zBooleanValue;
                            r14 = r13;
                            companion3 = companion2;
                            iIntValue = ((Number) objRunInterruptible2).intValue();
                            io2 = Dispatchers.getIO();
                            function0 = new Function0() { // from class: com.mibot.cap.sandbox.AndroidSandbox$Companion$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return AndroidSandbox.Companion.launch$lambda$7(thread3);
                                }
                            };
                            androidSandbox$Companion$launch$2.L$0 = companion3;
                            androidSandbox$Companion$launch$2.L$1 = r14;
                            androidSandbox$Companion$launch$2.L$2 = r11;
                            androidSandbox$Companion$launch$2.L$3 = thread3;
                            androidSandbox$Companion$launch$2.J$0 = jNanoTime;
                            androidSandbox$Companion$launch$2.Z$0 = z;
                            androidSandbox$Companion$launch$2.I$0 = iIntValue;
                            androidSandbox$Companion$launch$2.label = 4;
                            if (InterruptibleKt.runInterruptible(io2, function0, androidSandbox$Companion$launch$2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            i = iIntValue;
                            r17 = r11;
                            r16 = r14;
                            r15 = companion3;
                            if (thread3.isAlive()) {
                                Result.Companion companion9 = Result.INSTANCE;
                                r16.getInputStream().close();
                                Result.m13175constructorimpl(Unit.INSTANCE);
                                break;
                            }
                            Pair<byte[], Long> pairSnapshot3 = r17.snapshot();
                            byte[] bArrComponent3 = pairSnapshot3.component1();
                            long jLongValue3 = pairSnapshot3.component2().longValue();
                            if (z) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            return new ProcOutcome(i, bArrComponent3, jLongValue3, z2, (System.nanoTime() - jNanoTime) / ((long) DurationKt.NANOS_IN_MILLIS));
                        case 3:
                            z = androidSandbox$Companion$launch$2.Z$0;
                            jNanoTime = androidSandbox$Companion$launch$2.J$0;
                            thread3 = (Thread) androidSandbox$Companion$launch$2.L$3;
                            OutputCollector outputCollector3 = (OutputCollector) androidSandbox$Companion$launch$2.L$2;
                            Process process2 = (Process) androidSandbox$Companion$launch$2.L$1;
                            Companion companion10 = (Companion) androidSandbox$Companion$launch$2.L$0;
                            ResultKt.throwOnFailure(obj);
                            objRunInterruptible2 = obj;
                            r11 = outputCollector3;
                            r14 = process2;
                            companion3 = companion10;
                            iIntValue = ((Number) objRunInterruptible2).intValue();
                            io2 = Dispatchers.getIO();
                            function0 = new Function0() { // from class: com.mibot.cap.sandbox.AndroidSandbox$Companion$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return AndroidSandbox.Companion.launch$lambda$7(thread3);
                                }
                            };
                            androidSandbox$Companion$launch$2.L$0 = companion3;
                            androidSandbox$Companion$launch$2.L$1 = r14;
                            androidSandbox$Companion$launch$2.L$2 = r11;
                            androidSandbox$Companion$launch$2.L$3 = thread3;
                            androidSandbox$Companion$launch$2.J$0 = jNanoTime;
                            androidSandbox$Companion$launch$2.Z$0 = z;
                            androidSandbox$Companion$launch$2.I$0 = iIntValue;
                            androidSandbox$Companion$launch$2.label = 4;
                            if (InterruptibleKt.runInterruptible(io2, function0, androidSandbox$Companion$launch$2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            i = iIntValue;
                            r17 = r11;
                            r16 = r14;
                            r15 = companion3;
                            if (thread3.isAlive()) {
                                Result.Companion companion11 = Result.INSTANCE;
                                r16.getInputStream().close();
                                Result.m13175constructorimpl(Unit.INSTANCE);
                                break;
                            }
                            Pair<byte[], Long> pairSnapshot4 = r17.snapshot();
                            byte[] bArrComponent4 = pairSnapshot4.component1();
                            long jLongValue4 = pairSnapshot4.component2().longValue();
                            if (z) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            return new ProcOutcome(i, bArrComponent4, jLongValue4, z2, (System.nanoTime() - jNanoTime) / ((long) DurationKt.NANOS_IN_MILLIS));
                        case 4:
                            int i2 = androidSandbox$Companion$launch$2.I$0;
                            z = androidSandbox$Companion$launch$2.Z$0;
                            jNanoTime = androidSandbox$Companion$launch$2.J$0;
                            thread3 = (Thread) androidSandbox$Companion$launch$2.L$3;
                            OutputCollector outputCollector4 = (OutputCollector) androidSandbox$Companion$launch$2.L$2;
                            Process process3 = (Process) androidSandbox$Companion$launch$2.L$1;
                            Companion companion12 = (Companion) androidSandbox$Companion$launch$2.L$0;
                            ResultKt.throwOnFailure(obj);
                            i = i2;
                            r17 = outputCollector4;
                            r16 = process3;
                            r15 = companion12;
                            if (thread3.isAlive()) {
                                Result.Companion companion13 = Result.INSTANCE;
                                r16.getInputStream().close();
                                Result.m13175constructorimpl(Unit.INSTANCE);
                                break;
                            }
                            Pair<byte[], Long> pairSnapshot5 = r17.snapshot();
                            byte[] bArrComponent5 = pairSnapshot5.component1();
                            long jLongValue5 = pairSnapshot5.component2().longValue();
                            if (z) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            return new ProcOutcome(i, bArrComponent5, jLongValue5, z2, (System.nanoTime() - jNanoTime) / ((long) DurationKt.NANOS_IN_MILLIS));
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (CancellationException e) {
                    Process process4 = (Process) outputCollector.element;
                    if (process4 != null) {
                        r12.abandon(process4);
                    }
                    throw e;
                }
            } catch (CancellationException e2) {
                r15.abandon(r16);
                throw e2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit launch$lambda$4(Process $p, OutputCollector $collector) {
            Companion companion = AndroidSandbox.INSTANCE;
            try {
                Result.Companion companion2 = Result.INSTANCE;
                InputStream inputStream = $p.getInputStream();
                try {
                    InputStream p0 = inputStream;
                    $collector.drain(p0);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(inputStream, null);
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(inputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                Result.Companion companion3 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th3));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean launch$lambda$5(Process $p, long $limitMs) {
            return $p.waitFor($limitMs, TimeUnit.MILLISECONDS);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit launch$lambda$7(Thread $reader) throws InterruptedException {
            $reader.join(2000L);
            return Unit.INSTANCE;
        }

        private final void abandon(final Process p) {
            p.destroy();
            ThreadsKt.thread((21 & 1) != 0, (21 & 2) != 0 ? false : true, (21 & 4) != 0 ? null : null, (21 & 8) != 0 ? null : "mika-sandbox-reaper", (21 & 16) != 0 ? -1 : 0, new Function0() { // from class: com.mibot.cap.sandbox.AndroidSandbox$Companion$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AndroidSandbox.Companion.abandon$lambda$9(p);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit abandon$lambda$9(Process $p) {
            if (!$p.waitFor(3000L, TimeUnit.MILLISECONDS)) {
                $p.destroyForcibly();
            }
            return Unit.INSTANCE;
        }
    }
}
