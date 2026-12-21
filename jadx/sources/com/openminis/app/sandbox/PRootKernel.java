package com.openminis.app.sandbox;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.ProxyInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.provider.DocumentsContract;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.openminis.app.data.FileMentionIndex;
import com.openminis.app.data.MountedFoldersStore;
import com.openminis.app.data.repository.WebAppShortcutRepository;
import com.openminis.app.network.ShellTransparentNet;
import com.openminis.app.ui.navigation.Routes;
import com.openminis.app.ui.sandbox.MirrorSpeedTestViewModel;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.acra.ACRAConstants;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: PRootKernel.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\u000f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0005J\u001d\u0010 \u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u0005H\u0000¢\u0006\u0002\b%J\u0016\u0010*\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\"H\u0086@¢\u0006\u0002\u0010+J\u0016\u0010,\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\"H\u0082@¢\u0006\u0002\u0010+J\u0016\u0010-\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u0005J\u000e\u00100\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u0005J\u000e\u00101\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\"J\u000e\u00102\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u0005J\u0006\u00103\u001a\u00020\u000bJ\u000e\u0010<\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\"J\u001e\u0010=\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\"2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00050?H\u0002J\u000e\u0010@\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u0005J\u0014\u0010A\u001a\b\u0012\u0004\u0012\u00020C0B2\u0006\u0010!\u001a\u00020\"J\u001a\u0010D\u001a\u0004\u0018\u00010\u00052\u0006\u0010E\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010F\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"H\u0002J\u001a\u0010G\u001a\u0004\u0018\u00010\u00052\u0006\u0010H\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"H\u0002J\u0006\u0010I\u001a\u00020\u0005J\u0006\u0010J\u001a\u00020\u0005J\u001a\u0010M\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050N2\u0006\u0010!\u001a\u00020\"J\u001a\u0010O\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050N2\u0006\u0010!\u001a\u00020\"J\u0014\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00050B2\u0006\u0010Q\u001a\u00020\u0005J \u0010S\u001a\u0004\u0018\u00010\u001f2\u0006\u0010#\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"J\u0010\u0010T\u001a\u0004\u0018\u00010\u001f2\u0006\u0010.\u001a\u00020\u0005J\u0010\u0010U\u001a\u00020\u000b2\u0006\u0010V\u001a\u00020\u001fH\u0002J\u0010\u0010W\u001a\u00020\u000b2\u0006\u0010X\u001a\u00020\u001fH\u0002J\u001e\u0010Y\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\"2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00050BH\u0002J\u0015\u0010[\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"H\u0000¢\u0006\u0002\b\\R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001e\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u001e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010'\u001a\u00020&2\u0006\u0010\u0006\u001a\u00020&@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u000e\u00104\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001c\u00106\u001a\u0004\u0018\u000107X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0014\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00050BX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00050?X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006]"}, d2 = {"Lcom/openminis/app/sandbox/PRootKernel;", "", "<init>", "()V", "TAG", "", "value", "", "isBooted", "()Z", "markNeedsReboot", "", "nativeLibDir", "getNativeLibDir", "()Ljava/lang/String;", "prootLoaderPath", "getProotLoaderPath", "prootLoader32Path", "getProotLoader32Path", "rootfsManager", "Lcom/openminis/app/sandbox/RootfsManager;", "bootMutex", "Lkotlinx/coroutines/sync/Mutex;", "customEnvironment", "", "getCustomEnvironment", "()Ljava/util/Map;", "bindMounts", "getBindMounts", "legacySessionId", "legacyFilesDir", "Ljava/io/File;", "noteLegacySession", "context", "Landroid/content/Context;", "sessionId", "filesDir", "noteLegacySession$app_githubDebug", "", "legacyResolveCount", "getLegacyResolveCount", "()J", "boot", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bootLocked", "addBindMount", "linuxPath", "hostPath", "isPerSessionPath", "registerGlobalBindMounts", "removeBindMount", "clearBindMounts", "MOUNTS_LINUX_PREFIX", "GUARD_MARKER", "mountedFoldersStore", "Lcom/openminis/app/data/MountedFoldersStore;", "getMountedFoldersStore", "()Lcom/openminis/app/data/MountedFoldersStore;", "setMountedFoldersStore", "(Lcom/openminis/app/data/MountedFoldersStore;)V", "applyMountedFoldersSnapshot", "materializeMountTargets", "desiredLinuxPaths", "", "isLinuxPathUnderReadOnlyMount", "mountEntriesForIndex", "", "Lcom/openminis/app/data/FileMentionIndex$MountEntry;", "resolveTreeUriToHostPath", "treeUriString", "storageAccessDiag", "resolveVolumeRoot", "volumeId", "posixTz", "updateTimezone", "PROXY_KEYS", "PROXY_NO_PROXY", "systemProxyEnv", "", "updateProxy", "buildProotCommand", "shellCommand", "perSessionSubdirs", "resolveSessionHostPath", "resolveHostPath", "installHandlerStubs", "rootfsDir", "installShellWrappers", "binDir", "installMountWriteGuards", "readOnlyLinuxPrefixes", "getProotTmpDir", "getProotTmpDir$app_githubDebug", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PRootKernel {
    private static final String GUARD_MARKER = "minis-mount-readonly-guard";
    private static final String MOUNTS_LINUX_PREFIX = "/var/minis/mounts/";
    private static final String PROXY_NO_PROXY = "localhost,127.0.0.1,::1";
    private static final String TAG = "PRootKernel";
    private static boolean isBooted;
    private static volatile File legacyFilesDir;
    private static volatile long legacyResolveCount;
    private static volatile String legacySessionId;
    private static volatile MountedFoldersStore mountedFoldersStore;
    private static RootfsManager rootfsManager;
    public static final PRootKernel INSTANCE = new PRootKernel();
    private static String nativeLibDir = "";
    private static String prootLoaderPath = "";
    private static String prootLoader32Path = "";
    private static final Mutex bootMutex = MutexKt.Mutex$default(false, 1, null);
    private static final Map<String, String> customEnvironment = new LinkedHashMap();
    private static final Map<String, String> bindMounts = new LinkedHashMap();
    private static final List<String> PROXY_KEYS = CollectionsKt.listOf((Object[]) new String[]{"http_proxy", "https_proxy", "HTTP_PROXY", "HTTPS_PROXY", "no_proxy", "NO_PROXY"});
    private static final Set<String> perSessionSubdirs = CollectionsKt.toSet(SessionMounts.INSTANCE.getSESSION_SUBDIRS());
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.sandbox.PRootKernel$boot$1, reason: invalid class name */
    /* JADX INFO: compiled from: PRootKernel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.PRootKernel", f = "PRootKernel.kt", i = {0, 0, 1}, l = {1094, 123}, m = "boot", n = {"context", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PRootKernel.this.boot(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.PRootKernel$bootLocked$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PRootKernel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.PRootKernel", f = "PRootKernel.kt", i = {0, 0, 1, 1, 2, 2}, l = {129, 130, 135}, m = "bootLocked", n = {"this", "context", "this", "context", "this", "context"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    static final class C16931 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C16931(Continuation<? super C16931> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PRootKernel.this.bootLocked(null, this);
        }
    }

    private PRootKernel() {
    }

    public final boolean isBooted() {
        return isBooted;
    }

    public final void markNeedsReboot() {
        isBooted = false;
    }

    public final String getNativeLibDir() {
        return nativeLibDir;
    }

    public final String getProotLoaderPath() {
        return prootLoaderPath;
    }

    public final String getProotLoader32Path() {
        return prootLoader32Path;
    }

    public final Map<String, String> getCustomEnvironment() {
        return customEnvironment;
    }

    public final Map<String, String> getBindMounts() {
        return bindMounts;
    }

    public final void noteLegacySession(Context context, String sessionId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        File filesDir = context.getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
        noteLegacySession$app_githubDebug(filesDir, sessionId);
    }

    public final void noteLegacySession$app_githubDebug(File filesDir, String sessionId) {
        Intrinsics.checkNotNullParameter(filesDir, "filesDir");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        legacyFilesDir = filesDir;
        legacySessionId = sessionId;
    }

    public final long getLegacyResolveCount() {
        return legacyResolveCount;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0076 A[Catch: all -> 0x009d, TryCatch #1 {all -> 0x009d, blocks: (B:27:0x0072, B:29:0x0076, B:30:0x007d), top: B:45:0x0072 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x007d A[Catch: all -> 0x009d, TRY_LEAVE, TryCatch #1 {all -> 0x009d, blocks: (B:27:0x0072, B:29:0x0076, B:30:0x007d), top: B:45:0x0072 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x008d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x008e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object boot(Context context, Continuation<? super Unit> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Context context2;
        Object owner$iv;
        Mutex $this$withLock_u24default$iv;
        PRootKernel pRootKernel;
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
                context2 = context;
                if (isBooted) {
                    Log.d(TAG, "Already booted");
                    return Unit.INSTANCE;
                }
                Mutex $this$withLock_u24default$iv2 = bootMutex;
                owner$iv = null;
                anonymousClass1.L$0 = context2;
                anonymousClass1.L$1 = $this$withLock_u24default$iv2;
                anonymousClass1.label = 1;
                if ($this$withLock_u24default$iv2.lock(null, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                try {
                    if (isBooted) {
                        Log.d(TAG, "Already booted (post-lock)");
                    } else {
                        pRootKernel = INSTANCE;
                        anonymousClass1.L$0 = $this$withLock_u24default$iv;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.label = 2;
                        if (pRootKernel.bootLocked(context2, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv;
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    throw th;
                }
            case 1:
                owner$iv = null;
                $this$withLock_u24default$iv = (Mutex) anonymousClass1.L$1;
                context2 = (Context) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                if (isBooted) {
                    Log.d(TAG, "Already booted (post-lock)");
                } else {
                    pRootKernel = INSTANCE;
                    anonymousClass1.L$0 = $this$withLock_u24default$iv;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 2;
                    if (pRootKernel.bootLocked(context2, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                Unit unit2 = Unit.INSTANCE;
                $this$withLock_u24default$iv.unlock(owner$iv);
                return Unit.INSTANCE;
            case 2:
                owner$iv = null;
                $this$withLock_u24default$iv = (Mutex) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    Unit unit3 = Unit.INSTANCE;
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x0079  */
    /* JADX WARN: Code duplicated, block: B:26:0x008a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x008f  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:42:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:51:0x0101  */
    /* JADX WARN: Code duplicated, block: B:54:0x0160  */
    /* JADX WARN: Code duplicated, block: B:57:0x0194  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:63:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:64:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object bootLocked(Context context, Continuation<? super Unit> continuation) {
        C16931 c16931;
        PRootKernel pRootKernel;
        RootfsManager rootfsManager2;
        RootfsManager rootfsManager3;
        PRootKernel pRootKernel2;
        RootfsManager rootfsManager4;
        RootfsManager rootfsManager5;
        File loaderPath;
        RootfsManager rootfsManager6;
        File loader32Path;
        RootfsManager rootfsManager7;
        RootfsManager rootfsManager8;
        RootfsManager rootfsManager9;
        RootfsManager rootfsManager10;
        if (continuation instanceof C16931) {
            c16931 = (C16931) continuation;
            if ((c16931.label & Integer.MIN_VALUE) != 0) {
                c16931.label -= Integer.MIN_VALUE;
            } else {
                c16931 = new C16931(continuation);
            }
        } else {
            c16931 = new C16931(continuation);
        }
        Object $result = c16931.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        RootfsManager rootfsManager11 = null;
        switch (c16931.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                pRootKernel = this;
                rootfsManager = RootfsManager.INSTANCE.getInstance(context);
                RootfsManager rootfsManager12 = rootfsManager;
                if (rootfsManager12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                    rootfsManager12 = null;
                }
                c16931.L$0 = pRootKernel;
                c16931.L$1 = context;
                c16931.label = 1;
                if (rootfsManager12.installIfNeeded(c16931) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                rootfsManager2 = rootfsManager;
                if (rootfsManager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                    rootfsManager2 = null;
                }
                c16931.L$0 = pRootKernel;
                c16931.L$1 = context;
                c16931.label = 2;
                if (rootfsManager2.installProotIfNeeded(c16931) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                rootfsManager3 = rootfsManager;
                if (rootfsManager3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                    rootfsManager3 = null;
                }
                c16931.L$0 = pRootKernel;
                c16931.L$1 = context;
                c16931.label = 3;
                if (rootfsManager3.applyDefaultMountOverlay(c16931) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pRootKernel2 = pRootKernel;
                MirrorSpeedTestViewModel.INSTANCE.applyAllActiveMirrors(context);
                MirrorSpeedTestViewModel.INSTANCE.autoDetectOnceIfNeeded(context);
                rootfsManager4 = rootfsManager;
                if (rootfsManager4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                    rootfsManager4 = null;
                }
                rootfsManager4.refreshDns();
                rootfsManager5 = rootfsManager;
                if (rootfsManager5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                    rootfsManager5 = null;
                }
                nativeLibDir = rootfsManager5.getNativeLibDir().getAbsolutePath();
                rootfsManager6 = rootfsManager;
                if (rootfsManager6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                    rootfsManager6 = null;
                }
                loaderPath = new File(rootfsManager6.getNativeLibDir(), "libproot-loader.so");
                rootfsManager7 = rootfsManager;
                if (rootfsManager7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                    rootfsManager7 = null;
                }
                loader32Path = new File(rootfsManager7.getNativeLibDir(), "libproot-loader32.so");
                if (loaderPath.exists()) {
                    prootLoaderPath = loaderPath.getAbsolutePath();
                }
                if (loader32Path.exists()) {
                    prootLoader32Path = loader32Path.getAbsolutePath();
                }
                customEnvironment.putIfAbsent("PATH", "/usr/local/sbin:/usr/local/bin:/usr/sbin:/usr/bin:/sbin:/bin:/opt/bin");
                customEnvironment.putIfAbsent("HOME", "/root");
                customEnvironment.put("BROWSER", "/usr/local/bin/minis-open");
                customEnvironment.putIfAbsent("ENV", "/etc/profile");
                customEnvironment.putIfAbsent("CHARSET", ACRAConstants.UTF8);
                customEnvironment.putIfAbsent("NO_COLOR", "1");
                customEnvironment.putIfAbsent("PYTHONDONTWRITEBYTECODE", "1");
                customEnvironment.putIfAbsent("GOMAXPROCS", ExifInterface.GPS_MEASUREMENT_2D);
                customEnvironment.putIfAbsent("UV_LINK_MODE", "symlink");
                if (!customEnvironment.containsKey("GIT_CONFIG_COUNT")) {
                    customEnvironment.putIfAbsent("GIT_CONFIG_COUNT", "1");
                    customEnvironment.putIfAbsent("GIT_CONFIG_KEY_0", "core.createObject");
                    customEnvironment.putIfAbsent("GIT_CONFIG_VALUE_0", "rename");
                }
                customEnvironment.put("TZ", pRootKernel2.posixTz());
                customEnvironment.putAll(pRootKernel2.systemProxyEnv(context));
                pRootKernel2.registerGlobalBindMounts(context);
                NativeOffloadServer nativeOffloadServer = NativeOffloadServer.INSTANCE;
                rootfsManager8 = rootfsManager;
                if (rootfsManager8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                    rootfsManager8 = null;
                }
                nativeOffloadServer.start(rootfsManager8.getRootfsDir());
                rootfsManager9 = rootfsManager;
                if (rootfsManager9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                    rootfsManager9 = null;
                }
                pRootKernel2.installHandlerStubs(rootfsManager9.getRootfsDir());
                pRootKernel2.applyMountedFoldersSnapshot(context);
                isBooted = true;
                rootfsManager10 = rootfsManager;
                if (rootfsManager10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                } else {
                    rootfsManager11 = rootfsManager10;
                }
                Log.i(TAG, "PRoot kernel booted rootfs=" + rootfsManager11.getRootfsDir().getAbsolutePath() + " nativeLibDir=" + nativeLibDir + " loader=" + prootLoaderPath + " bindMounts=" + bindMounts.size() + " offloadHandlers=" + CollectionsKt.sorted(NativeOffloadServer.INSTANCE.getRegisteredHandlers()));
                return Unit.INSTANCE;
            case 1:
                context = (Context) c16931.L$1;
                pRootKernel = (PRootKernel) c16931.L$0;
                ResultKt.throwOnFailure($result);
                rootfsManager2 = rootfsManager;
                if (rootfsManager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                    rootfsManager2 = null;
                }
                c16931.L$0 = pRootKernel;
                c16931.L$1 = context;
                c16931.label = 2;
                if (rootfsManager2.installProotIfNeeded(c16931) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                rootfsManager3 = rootfsManager;
                if (rootfsManager3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                    rootfsManager3 = null;
                }
                c16931.L$0 = pRootKernel;
                c16931.L$1 = context;
                c16931.label = 3;
                if (rootfsManager3.applyDefaultMountOverlay(c16931) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pRootKernel2 = pRootKernel;
                MirrorSpeedTestViewModel.INSTANCE.applyAllActiveMirrors(context);
                MirrorSpeedTestViewModel.INSTANCE.autoDetectOnceIfNeeded(context);
                rootfsManager4 = rootfsManager;
                if (rootfsManager4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                    rootfsManager4 = null;
                }
                rootfsManager4.refreshDns();
                rootfsManager5 = rootfsManager;
                if (rootfsManager5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                    rootfsManager5 = null;
                }
                nativeLibDir = rootfsManager5.getNativeLibDir().getAbsolutePath();
                rootfsManager6 = rootfsManager;
                if (rootfsManager6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                    rootfsManager6 = null;
                }
                loaderPath = new File(rootfsManager6.getNativeLibDir(), "libproot-loader.so");
                rootfsManager7 = rootfsManager;
                if (rootfsManager7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                    rootfsManager7 = null;
                }
                loader32Path = new File(rootfsManager7.getNativeLibDir(), "libproot-loader32.so");
                if (loaderPath.exists()) {
                    prootLoaderPath = loaderPath.getAbsolutePath();
                }
                if (loader32Path.exists()) {
                    prootLoader32Path = loader32Path.getAbsolutePath();
                }
                customEnvironment.putIfAbsent("PATH", "/usr/local/sbin:/usr/local/bin:/usr/sbin:/usr/bin:/sbin:/bin:/opt/bin");
                customEnvironment.putIfAbsent("HOME", "/root");
                customEnvironment.put("BROWSER", "/usr/local/bin/minis-open");
                customEnvironment.putIfAbsent("ENV", "/etc/profile");
                customEnvironment.putIfAbsent("CHARSET", ACRAConstants.UTF8);
                customEnvironment.putIfAbsent("NO_COLOR", "1");
                customEnvironment.putIfAbsent("PYTHONDONTWRITEBYTECODE", "1");
                customEnvironment.putIfAbsent("GOMAXPROCS", ExifInterface.GPS_MEASUREMENT_2D);
                customEnvironment.putIfAbsent("UV_LINK_MODE", "symlink");
                if (!customEnvironment.containsKey("GIT_CONFIG_COUNT")) {
                    customEnvironment.putIfAbsent("GIT_CONFIG_COUNT", "1");
                    customEnvironment.putIfAbsent("GIT_CONFIG_KEY_0", "core.createObject");
                    customEnvironment.putIfAbsent("GIT_CONFIG_VALUE_0", "rename");
                }
                customEnvironment.put("TZ", pRootKernel2.posixTz());
                customEnvironment.putAll(pRootKernel2.systemProxyEnv(context));
                pRootKernel2.registerGlobalBindMounts(context);
                NativeOffloadServer nativeOffloadServer2 = NativeOffloadServer.INSTANCE;
                rootfsManager8 = rootfsManager;
                if (rootfsManager8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                    rootfsManager8 = null;
                }
                nativeOffloadServer2.start(rootfsManager8.getRootfsDir());
                rootfsManager9 = rootfsManager;
                if (rootfsManager9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                    rootfsManager9 = null;
                }
                pRootKernel2.installHandlerStubs(rootfsManager9.getRootfsDir());
                pRootKernel2.applyMountedFoldersSnapshot(context);
                isBooted = true;
                rootfsManager10 = rootfsManager;
                if (rootfsManager10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                } else {
                    rootfsManager11 = rootfsManager10;
                }
                Log.i(TAG, "PRoot kernel booted rootfs=" + rootfsManager11.getRootfsDir().getAbsolutePath() + " nativeLibDir=" + nativeLibDir + " loader=" + prootLoaderPath + " bindMounts=" + bindMounts.size() + " offloadHandlers=" + CollectionsKt.sorted(NativeOffloadServer.INSTANCE.getRegisteredHandlers()));
                return Unit.INSTANCE;
            case 2:
                context = (Context) c16931.L$1;
                pRootKernel = (PRootKernel) c16931.L$0;
                ResultKt.throwOnFailure($result);
                rootfsManager3 = rootfsManager;
                if (rootfsManager3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                    rootfsManager3 = null;
                }
                c16931.L$0 = pRootKernel;
                c16931.L$1 = context;
                c16931.label = 3;
                if (rootfsManager3.applyDefaultMountOverlay(c16931) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pRootKernel2 = pRootKernel;
                MirrorSpeedTestViewModel.INSTANCE.applyAllActiveMirrors(context);
                MirrorSpeedTestViewModel.INSTANCE.autoDetectOnceIfNeeded(context);
                rootfsManager4 = rootfsManager;
                if (rootfsManager4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                    rootfsManager4 = null;
                }
                rootfsManager4.refreshDns();
                rootfsManager5 = rootfsManager;
                if (rootfsManager5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                    rootfsManager5 = null;
                }
                nativeLibDir = rootfsManager5.getNativeLibDir().getAbsolutePath();
                rootfsManager6 = rootfsManager;
                if (rootfsManager6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                    rootfsManager6 = null;
                }
                loaderPath = new File(rootfsManager6.getNativeLibDir(), "libproot-loader.so");
                rootfsManager7 = rootfsManager;
                if (rootfsManager7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                    rootfsManager7 = null;
                }
                loader32Path = new File(rootfsManager7.getNativeLibDir(), "libproot-loader32.so");
                if (loaderPath.exists()) {
                    prootLoaderPath = loaderPath.getAbsolutePath();
                }
                if (loader32Path.exists()) {
                    prootLoader32Path = loader32Path.getAbsolutePath();
                }
                customEnvironment.putIfAbsent("PATH", "/usr/local/sbin:/usr/local/bin:/usr/sbin:/usr/bin:/sbin:/bin:/opt/bin");
                customEnvironment.putIfAbsent("HOME", "/root");
                customEnvironment.put("BROWSER", "/usr/local/bin/minis-open");
                customEnvironment.putIfAbsent("ENV", "/etc/profile");
                customEnvironment.putIfAbsent("CHARSET", ACRAConstants.UTF8);
                customEnvironment.putIfAbsent("NO_COLOR", "1");
                customEnvironment.putIfAbsent("PYTHONDONTWRITEBYTECODE", "1");
                customEnvironment.putIfAbsent("GOMAXPROCS", ExifInterface.GPS_MEASUREMENT_2D);
                customEnvironment.putIfAbsent("UV_LINK_MODE", "symlink");
                if (!customEnvironment.containsKey("GIT_CONFIG_COUNT")) {
                    customEnvironment.putIfAbsent("GIT_CONFIG_COUNT", "1");
                    customEnvironment.putIfAbsent("GIT_CONFIG_KEY_0", "core.createObject");
                    customEnvironment.putIfAbsent("GIT_CONFIG_VALUE_0", "rename");
                }
                customEnvironment.put("TZ", pRootKernel2.posixTz());
                customEnvironment.putAll(pRootKernel2.systemProxyEnv(context));
                pRootKernel2.registerGlobalBindMounts(context);
                NativeOffloadServer nativeOffloadServer3 = NativeOffloadServer.INSTANCE;
                rootfsManager8 = rootfsManager;
                if (rootfsManager8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                    rootfsManager8 = null;
                }
                nativeOffloadServer3.start(rootfsManager8.getRootfsDir());
                rootfsManager9 = rootfsManager;
                if (rootfsManager9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                    rootfsManager9 = null;
                }
                pRootKernel2.installHandlerStubs(rootfsManager9.getRootfsDir());
                pRootKernel2.applyMountedFoldersSnapshot(context);
                isBooted = true;
                rootfsManager10 = rootfsManager;
                if (rootfsManager10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                } else {
                    rootfsManager11 = rootfsManager10;
                }
                Log.i(TAG, "PRoot kernel booted rootfs=" + rootfsManager11.getRootfsDir().getAbsolutePath() + " nativeLibDir=" + nativeLibDir + " loader=" + prootLoaderPath + " bindMounts=" + bindMounts.size() + " offloadHandlers=" + CollectionsKt.sorted(NativeOffloadServer.INSTANCE.getRegisteredHandlers()));
                return Unit.INSTANCE;
            case 3:
                context = (Context) c16931.L$1;
                pRootKernel2 = (PRootKernel) c16931.L$0;
                ResultKt.throwOnFailure($result);
                MirrorSpeedTestViewModel.INSTANCE.applyAllActiveMirrors(context);
                MirrorSpeedTestViewModel.INSTANCE.autoDetectOnceIfNeeded(context);
                rootfsManager4 = rootfsManager;
                if (rootfsManager4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                    rootfsManager4 = null;
                }
                rootfsManager4.refreshDns();
                rootfsManager5 = rootfsManager;
                if (rootfsManager5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                    rootfsManager5 = null;
                }
                nativeLibDir = rootfsManager5.getNativeLibDir().getAbsolutePath();
                rootfsManager6 = rootfsManager;
                if (rootfsManager6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                    rootfsManager6 = null;
                }
                loaderPath = new File(rootfsManager6.getNativeLibDir(), "libproot-loader.so");
                rootfsManager7 = rootfsManager;
                if (rootfsManager7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                    rootfsManager7 = null;
                }
                loader32Path = new File(rootfsManager7.getNativeLibDir(), "libproot-loader32.so");
                if (loaderPath.exists()) {
                    prootLoaderPath = loaderPath.getAbsolutePath();
                }
                if (loader32Path.exists()) {
                    prootLoader32Path = loader32Path.getAbsolutePath();
                }
                customEnvironment.putIfAbsent("PATH", "/usr/local/sbin:/usr/local/bin:/usr/sbin:/usr/bin:/sbin:/bin:/opt/bin");
                customEnvironment.putIfAbsent("HOME", "/root");
                customEnvironment.put("BROWSER", "/usr/local/bin/minis-open");
                customEnvironment.putIfAbsent("ENV", "/etc/profile");
                customEnvironment.putIfAbsent("CHARSET", ACRAConstants.UTF8);
                customEnvironment.putIfAbsent("NO_COLOR", "1");
                customEnvironment.putIfAbsent("PYTHONDONTWRITEBYTECODE", "1");
                customEnvironment.putIfAbsent("GOMAXPROCS", ExifInterface.GPS_MEASUREMENT_2D);
                customEnvironment.putIfAbsent("UV_LINK_MODE", "symlink");
                if (!customEnvironment.containsKey("GIT_CONFIG_COUNT")) {
                    customEnvironment.putIfAbsent("GIT_CONFIG_COUNT", "1");
                    customEnvironment.putIfAbsent("GIT_CONFIG_KEY_0", "core.createObject");
                    customEnvironment.putIfAbsent("GIT_CONFIG_VALUE_0", "rename");
                }
                customEnvironment.put("TZ", pRootKernel2.posixTz());
                customEnvironment.putAll(pRootKernel2.systemProxyEnv(context));
                pRootKernel2.registerGlobalBindMounts(context);
                NativeOffloadServer nativeOffloadServer4 = NativeOffloadServer.INSTANCE;
                rootfsManager8 = rootfsManager;
                if (rootfsManager8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                    rootfsManager8 = null;
                }
                nativeOffloadServer4.start(rootfsManager8.getRootfsDir());
                rootfsManager9 = rootfsManager;
                if (rootfsManager9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                    rootfsManager9 = null;
                }
                pRootKernel2.installHandlerStubs(rootfsManager9.getRootfsDir());
                pRootKernel2.applyMountedFoldersSnapshot(context);
                isBooted = true;
                rootfsManager10 = rootfsManager;
                if (rootfsManager10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                } else {
                    rootfsManager11 = rootfsManager10;
                }
                Log.i(TAG, "PRoot kernel booted rootfs=" + rootfsManager11.getRootfsDir().getAbsolutePath() + " nativeLibDir=" + nativeLibDir + " loader=" + prootLoaderPath + " bindMounts=" + bindMounts.size() + " offloadHandlers=" + CollectionsKt.sorted(NativeOffloadServer.INSTANCE.getRegisteredHandlers()));
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void addBindMount(String linuxPath, String hostPath) {
        Intrinsics.checkNotNullParameter(linuxPath, "linuxPath");
        Intrinsics.checkNotNullParameter(hostPath, "hostPath");
        if (isPerSessionPath(linuxPath)) {
            Log.e(TAG, "refusing per-session bind mount in the global table: " + linuxPath + " -> " + hostPath);
        } else {
            bindMounts.put(linuxPath, hostPath);
        }
    }

    public final boolean isPerSessionPath(String linuxPath) {
        Intrinsics.checkNotNullParameter(linuxPath, "linuxPath");
        if (!StringsKt.startsWith$default(linuxPath, "/var/minis/", false, 2, (Object) null)) {
            return false;
        }
        String sub = StringsKt.substringBefore$default(StringsKt.removePrefix(linuxPath, (CharSequence) "/var/minis/"), IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
        return perSessionSubdirs.contains(sub);
    }

    public final void registerGlobalBindMounts(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File globalBase = new File(context.getFilesDir(), "minis-global");
        Iterable $this$forEach$iv = CollectionsKt.listOf((Object[]) new String[]{Routes.MEMORY, Routes.SKILLS, WebAppShortcutRepository.SCOPE_SHARED, "mcp-servers"});
        for (Object element$iv : $this$forEach$iv) {
            String subdir = (String) element$iv;
            File hostDir = new File(globalBase, subdir);
            hostDir.mkdirs();
            bindMounts.put("/var/minis/" + subdir, hostDir.getAbsolutePath());
        }
    }

    public final void removeBindMount(String linuxPath) {
        Intrinsics.checkNotNullParameter(linuxPath, "linuxPath");
        bindMounts.remove(linuxPath);
    }

    public final void clearBindMounts() {
        bindMounts.clear();
    }

    public final MountedFoldersStore getMountedFoldersStore() {
        return mountedFoldersStore;
    }

    public final void setMountedFoldersStore(MountedFoldersStore mountedFoldersStore2) {
        mountedFoldersStore = mountedFoldersStore2;
    }

    public final void applyMountedFoldersSnapshot(Context context) {
        Map map;
        StateFlow<List<MountedFoldersStore.Entry>> entries;
        List<MountedFoldersStore.Entry> value;
        StateFlow<List<MountedFoldersStore.Entry>> entries2;
        Intrinsics.checkNotNullParameter(context, "context");
        MountedFoldersStore store = mountedFoldersStore;
        if (store == null) {
            map = MapsKt.emptyMap();
        } else {
            Iterable $this$mapNotNull$iv = store.getEntries().getValue();
            int $i$f$mapNotNull = 0;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                MountedFoldersStore.Entry entry = (MountedFoldersStore.Entry) element$iv$iv$iv;
                Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
                String host = INSTANCE.resolveTreeUriToHostPath(entry.getTreeUri(), context);
                Pair pair = host == null ? null : TuplesKt.to(MOUNTS_LINUX_PREFIX + entry.getName(), host);
                if (pair != null) {
                    destination$iv$iv.add(pair);
                }
                $this$mapNotNull$iv = $this$mapNotNull$iv2;
                $i$f$mapNotNull = $i$f$mapNotNull;
            }
            map = MapsKt.toMap((List) destination$iv$iv);
        }
        Map desired = map;
        Iterable $this$filter$iv = bindMounts.keySet();
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            Iterable $this$filter$iv2 = $this$filter$iv;
            if (StringsKt.startsWith$default(it, MOUNTS_LINUX_PREFIX, false, 2, (Object) null)) {
                destination$iv$iv2.add(element$iv$iv);
            }
            $this$filter$iv = $this$filter$iv2;
        }
        Iterable $this$filter$iv3 = null;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv2 : (List) destination$iv$iv2) {
            String it2 = (String) element$iv$iv2;
            if (!desired.containsKey(it2)) {
                destination$iv$iv3.add(element$iv$iv2);
            }
        }
        List<String> stale = (List) destination$iv$iv3;
        for (String key : stale) {
            bindMounts.remove(key);
        }
        for (Map.Entry entry2 : desired.entrySet()) {
            String linuxPath = (String) entry2.getKey();
            String hostPath = (String) entry2.getValue();
            bindMounts.put(linuxPath, hostPath);
        }
        materializeMountTargets(context, desired.keySet());
        if (store != null && (entries2 = store.getEntries()) != null) {
            $this$filter$iv3 = (List) entries2.getValue();
        }
        if ($this$filter$iv3 == null) {
            $this$filter$iv3 = CollectionsKt.emptyList();
        }
        Iterable $this$filter$iv4 = $this$filter$iv3;
        int $i$f$filter = 0;
        Collection destination$iv$iv4 = new ArrayList();
        Iterable $this$filterTo$iv$iv = $this$filter$iv4;
        for (Object element$iv$iv3 : $this$filterTo$iv$iv) {
            MountedFoldersStore.Entry it3 = (MountedFoldersStore.Entry) element$iv$iv3;
            Iterable $this$map$iv = desired.keySet();
            Iterable $this$filter$iv5 = $this$filter$iv4;
            Collection destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                int $i$f$filter2 = $i$f$filter;
                String k = (String) item$iv$iv;
                destination$iv$iv5.add(StringsKt.removePrefix(k, (CharSequence) MOUNTS_LINUX_PREFIX));
                $i$f$filter = $i$f$filter2;
                $this$filterTo$iv$iv = $this$filterTo$iv$iv;
            }
            int $i$f$filter3 = $i$f$filter;
            Iterable $this$filterTo$iv$iv2 = $this$filterTo$iv$iv;
            if (((List) destination$iv$iv5).contains(it3.getName())) {
                destination$iv$iv4.add(element$iv$iv3);
            }
            $this$filter$iv4 = $this$filter$iv5;
            $i$f$filter = $i$f$filter3;
            $this$filterTo$iv$iv = $this$filterTo$iv$iv2;
        }
        Iterable $this$filterNot$iv = (List) destination$iv$iv4;
        Collection destination$iv$iv6 = new ArrayList();
        for (Object element$iv$iv4 : $this$filterNot$iv) {
            MountedFoldersStore.Entry it4 = (MountedFoldersStore.Entry) element$iv$iv4;
            if (!it4.getEffectiveWritable()) {
                destination$iv$iv6.add(element$iv$iv4);
            }
        }
        Iterable $this$map$iv2 = (List) destination$iv$iv6;
        Collection destination$iv$iv7 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            MountedFoldersStore.Entry it5 = (MountedFoldersStore.Entry) item$iv$iv2;
            destination$iv$iv7.add(MOUNTS_LINUX_PREFIX + it5.getName());
            $this$map$iv2 = $this$map$iv2;
        }
        List readOnlyLinuxPrefixes = (List) destination$iv$iv7;
        installMountWriteGuards(context, readOnlyLinuxPrefixes);
        int entryCount = (store == null || (entries = store.getEntries()) == null || (value = entries.getValue()) == null) ? 0 : value.size();
        Log.i(TAG, "applyMountedFoldersSnapshot: entries=" + entryCount + " active=" + desired.size() + " removed=" + stale.size() + StringUtils.SPACE + storageAccessDiag(context));
        if (entryCount > desired.size()) {
            Log.w(TAG, "applyMountedFoldersSnapshot: " + (entryCount - desired.size()) + " mount(s) dropped — host path unresolved or unreadable (see resolveTreeUriToHostPath warnings above)");
        }
    }

    private final void materializeMountTargets(Context context, Set<String> desiredLinuxPaths) {
        try {
            File rootfs = RootfsManager.INSTANCE.getInstance(context).getRootfsDir();
            File mountsRoot = new File(rootfs, "var/minis/mounts");
            mountsRoot.mkdirs();
            for (String linuxPath : desiredLinuxPaths) {
                String name = StringsKt.removePrefix(linuxPath, (CharSequence) MOUNTS_LINUX_PREFIX);
                File d = new File(mountsRoot, name);
                if (!d.exists()) {
                    d.mkdirs();
                }
            }
            Set<String> $this$map$iv = desiredLinuxPaths;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                String it = (String) item$iv$iv;
                destination$iv$iv.add(StringsKt.removePrefix(it, (CharSequence) MOUNTS_LINUX_PREFIX));
            }
            Set desiredNames = CollectionsKt.toSet((List) destination$iv$iv);
            File[] fileArrListFiles = mountsRoot.listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            for (File file : fileArrListFiles) {
                if (file.isDirectory() && !desiredNames.contains(file.getName())) {
                    Intrinsics.checkNotNull(file);
                    FilesKt.deleteRecursively(file);
                }
            }
        } catch (Throwable t) {
            Log.w(TAG, "materializeMountTargets: rootfs not yet available: " + t.getMessage());
        }
    }

    public final boolean isLinuxPathUnderReadOnlyMount(String linuxPath) {
        MountedFoldersStore store;
        Intrinsics.checkNotNullParameter(linuxPath, "linuxPath");
        Object obj = null;
        if (!StringsKt.startsWith$default(linuxPath, MOUNTS_LINUX_PREFIX, false, 2, (Object) null) || (store = mountedFoldersStore) == null) {
            return false;
        }
        String rest = StringsKt.removePrefix(linuxPath, (CharSequence) MOUNTS_LINUX_PREFIX);
        String name = StringsKt.substringBefore$default(rest, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
        if (name.length() == 0) {
            return false;
        }
        Iterable $this$firstOrNull$iv = store.getEntries().getValue();
        for (Object element$iv : $this$firstOrNull$iv) {
            MountedFoldersStore.Entry it = (MountedFoldersStore.Entry) element$iv;
            if (Intrinsics.areEqual(it.getName(), name)) {
                obj = element$iv;
                break;
            }
        }
        MountedFoldersStore.Entry entry = (MountedFoldersStore.Entry) obj;
        if (entry == null) {
            return false;
        }
        return !entry.getEffectiveWritable();
    }

    public final List<FileMentionIndex.MountEntry> mountEntriesForIndex(Context context) {
        Context context2 = context;
        Intrinsics.checkNotNullParameter(context2, "context");
        MountedFoldersStore store = mountedFoldersStore;
        if (store == null) {
            return CollectionsKt.emptyList();
        }
        Iterable $this$mapNotNull$iv = store.getEntries().getValue();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            MountedFoldersStore.Entry entry = (MountedFoldersStore.Entry) element$iv$iv$iv;
            MountedFoldersStore store2 = store;
            String host = INSTANCE.resolveTreeUriToHostPath(entry.getTreeUri(), context2);
            FileMentionIndex.MountEntry mountEntry = host == null ? null : new FileMentionIndex.MountEntry(entry.getName(), new File(host));
            if (mountEntry != null) {
                destination$iv$iv.add(mountEntry);
            }
            context2 = context;
            store = store2;
            $this$mapNotNull$iv = $this$mapNotNull$iv;
        }
        return (List) destination$iv$iv;
    }

    private final String resolveTreeUriToHostPath(String treeUriString, Context context) {
        try {
            Uri treeUri = Uri.parse(treeUriString);
            if (!Intrinsics.areEqual(treeUri.getAuthority(), "com.android.externalstorage.documents")) {
                return null;
            }
            String docId = DocumentsContract.getTreeDocumentId(treeUri);
            Intrinsics.checkNotNull(docId);
            boolean z = true;
            List parts = StringsKt.split$default((CharSequence) docId, new char[]{AbstractJsonLexerKt.COLON}, false, 2, 2, (Object) null);
            String volumeId = (String) CollectionsKt.getOrNull(parts, 0);
            String relPath = "";
            if (volumeId == null) {
                volumeId = "";
            }
            String str = (String) CollectionsKt.getOrNull(parts, 1);
            if (str != null) {
                relPath = str;
            }
            String volumeRoot = resolveVolumeRoot(volumeId, context);
            if (volumeRoot == null) {
                Log.w(TAG, "resolveTreeUriToHostPath: unknown volume '" + volumeId + "' for " + treeUriString);
                return null;
            }
            if (relPath.length() != 0) {
                z = false;
            }
            File candidate = z ? new File(volumeRoot) : new File(volumeRoot, relPath);
            if (candidate.exists() && candidate.canRead()) {
                String[] list = candidate.list();
                Integer childCount = list != null ? Integer.valueOf(list.length) : null;
                if (childCount == null) {
                    Log.w(TAG, "resolveTreeUriToHostPath: host=" + candidate.getAbsolutePath() + " canRead=true but list() returned null (readdir EACCES / scoped-storage filtered) — mount will appear empty. " + storageAccessDiag(context));
                } else {
                    Log.i(TAG, "resolveTreeUriToHostPath: host=" + candidate.getAbsolutePath() + " readable childCount=" + childCount);
                }
                return candidate.getAbsolutePath();
            }
            Log.w(TAG, "resolveTreeUriToHostPath: host=" + candidate.getAbsolutePath() + " exists=" + candidate.exists() + " canRead=" + candidate.canRead() + " — bind skipped");
            return null;
        } catch (Throwable t) {
            Log.w(TAG, "resolveTreeUriToHostPath failed for " + treeUriString + ": " + t.getMessage());
            return null;
        }
    }

    private final String storageAccessDiag(Context context) {
        String legacyOptIn;
        int sdk = Build.VERSION.SDK_INT;
        if (sdk >= 30) {
            return "sdk=" + sdk + " allFilesAccess=" + Environment.isExternalStorageManager();
        }
        boolean granted = context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0;
        if (sdk >= 29) {
            legacyOptIn = String.valueOf(Environment.isExternalStorageLegacy());
        } else {
            legacyOptIn = "n/a(pre-Q)";
        }
        return "sdk=" + sdk + " legacyStorageGranted=" + granted + " legacyExtStorageOptIn=" + legacyOptIn;
    }

    private final String resolveVolumeRoot(String volumeId, Context context) {
        if (!StringsKt.equals(volumeId, "primary", true)) {
            if (!(volumeId.length() == 0)) {
                Object systemService = context.getSystemService(Routes.STORAGE);
                StorageManager sm = systemService instanceof StorageManager ? (StorageManager) systemService : null;
                if (sm == null) {
                    return null;
                }
                for (StorageVolume volume : sm.getStorageVolumes()) {
                    String uuid = volume.getUuid();
                    if ((uuid != null && StringsKt.equals(uuid, volumeId, true)) && Build.VERSION.SDK_INT >= 30) {
                        File directory = volume.getDirectory();
                        if (directory != null) {
                            return directory.getAbsolutePath();
                        }
                        return null;
                    }
                }
                return null;
            }
        }
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory != null) {
            return externalStorageDirectory.getAbsolutePath();
        }
        return null;
    }

    public final String posixTz() {
        int offsetMs = TimeZone.getDefault().getOffset(System.currentTimeMillis());
        long secs = ((long) offsetMs) / 1000;
        long j = 3600;
        int hrs = (int) (secs / j);
        int mins = (int) ((Math.abs(secs) % j) / ((long) 60));
        int posixHrs = -hrs;
        String sign = posixHrs >= 0 ? "+" : "-";
        if (mins == 0) {
            return "LCL" + sign + Math.abs(posixHrs);
        }
        int iAbs = Math.abs(posixHrs);
        String str = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(mins)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return "LCL" + sign + iAbs + ":" + str;
    }

    public final String updateTimezone() {
        String tz = posixTz();
        customEnvironment.put("TZ", tz);
        Log.i(TAG, "Updated TZ=" + tz);
        return tz;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005d  */
    public final Map<String, String> systemProxyEnv(Context context) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object systemService = context.getSystemService("connectivity");
            ConnectivityManager cm = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            ProxyInfo info = cm != null ? cm.getDefaultProxy() : null;
            if (info != null) {
                String host = info.getHost();
                Intrinsics.checkNotNullExpressionValue(host, "getHost(...)");
                if (StringsKt.isBlank(host) || info.getPort() <= 0) {
                    str = "";
                } else {
                    str = "http://" + info.getHost() + ":" + info.getPort();
                }
            } else {
                str = "";
            }
        } catch (Throwable t) {
            Log.w(TAG, "Failed to read system proxy: " + t.getMessage());
            str = "";
        }
        String proxyUri = str;
        LinkedHashMap out = new LinkedHashMap();
        for (String key : PROXY_KEYS) {
            LinkedHashMap linkedHashMap = out;
            if (Intrinsics.areEqual(key, "no_proxy") || Intrinsics.areEqual(key, "NO_PROXY")) {
                str2 = proxyUri.length() > 0 ? "localhost,127.0.0.1,::1" : "";
            } else {
                str2 = proxyUri;
            }
            linkedHashMap.put(key, str2);
        }
        return out;
    }

    public final Map<String, String> updateProxy(Context context) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Map<String, String> mapSystemProxyEnv = systemProxyEnv(context);
        customEnvironment.putAll(mapSystemProxyEnv);
        String str2 = mapSystemProxyEnv.get("http_proxy");
        if (str2 == null) {
            str2 = "";
        }
        boolean hasProxy = str2.length() > 0;
        if (hasProxy) {
            str = "active=" + ((Object) mapSystemProxyEnv.get("http_proxy"));
        } else {
            str = "cleared";
        }
        Log.i(TAG, "Updated proxy — " + str);
        return mapSystemProxyEnv;
    }

    public final List<String> buildProotCommand(String shellCommand) {
        Intrinsics.checkNotNullParameter(shellCommand, "shellCommand");
        if (!isBooted) {
            throw new IllegalStateException("PRootKernel.boot() must be called before building commands".toString());
        }
        List cmd = new ArrayList();
        RootfsManager rootfsManager2 = rootfsManager;
        RootfsManager rootfsManager3 = null;
        if (rootfsManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
            rootfsManager2 = null;
        }
        String absolutePath = rootfsManager2.getProotBinary().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        cmd.add(absolutePath);
        cmd.add("-0");
        cmd.add("--link2symlink");
        cmd.add("-r");
        RootfsManager rootfsManager4 = rootfsManager;
        if (rootfsManager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
            rootfsManager4 = null;
        }
        String absolutePath2 = rootfsManager4.getRootfsDir().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
        cmd.add(absolutePath2);
        cmd.add("-b");
        cmd.add("/dev");
        cmd.add("-b");
        cmd.add("/proc");
        cmd.add("-b");
        cmd.add("/sys");
        cmd.add("-w");
        cmd.add("/root");
        for (Map.Entry<String, String> entry : bindMounts.entrySet()) {
            String linuxPath = entry.getKey();
            String hostPath = entry.getValue();
            cmd.add("-b");
            cmd.add(hostPath + ":" + linuxPath);
            if (StringsKt.startsWith$default(linuxPath, MOUNTS_LINUX_PREFIX, false, 2, (Object) null)) {
                Log.i(TAG, "proot bind mount: " + hostPath + " -> " + linuxPath);
            }
        }
        Set<String> registeredHandlers = NativeOffloadServer.INSTANCE.getRegisteredHandlers();
        if (!registeredHandlers.isEmpty() && NativeOffloadServer.awaitListening$default(NativeOffloadServer.INSTANCE, 0L, 1, null)) {
            cmd.add("--native-offload=" + NativeOffloadServer.INSTANCE.getSocketName() + ":" + CollectionsKt.joinToString$default(registeredHandlers, ",", null, null, 0, null, null, 62, null));
        }
        cmd.add("--fake-netlink");
        ShellTransparentNet shellTransparentNet = ShellTransparentNet.INSTANCE;
        RootfsManager rootfsManager5 = rootfsManager;
        if (rootfsManager5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
        } else {
            rootfsManager3 = rootfsManager5;
        }
        cmd.addAll(shellTransparentNet.prootArgs(rootfsManager3.getProotBinary()));
        cmd.add("/bin/sh");
        cmd.add("-c");
        cmd.add(shellCommand);
        Log.d(TAG, "proot cmd: " + CollectionsKt.joinToString$default(CollectionsKt.take(cmd, cmd.size() - 1), StringUtils.SPACE, null, null, 0, null, null, 62, null) + " <shellCommand " + shellCommand.length() + " bytes>");
        return cmd;
    }

    public final File resolveSessionHostPath(String sessionId, String linuxPath, Context context) {
        String subdir;
        String tail;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(linuxPath, "linuxPath");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!StringsKt.startsWith$default(linuxPath, "/var/minis/", false, 2, (Object) null)) {
            return resolveHostPath(linuxPath);
        }
        String rest = StringsKt.removePrefix(linuxPath, (CharSequence) "/var/minis/");
        int slash = StringsKt.indexOf$default((CharSequence) rest, IOUtils.DIR_SEPARATOR_UNIX, 0, false, 6, (Object) null);
        if (slash < 0) {
            subdir = rest;
        } else {
            subdir = rest.substring(0, slash);
            Intrinsics.checkNotNullExpressionValue(subdir, "substring(...)");
        }
        if (!perSessionSubdirs.contains(subdir)) {
            return resolveHostPath(linuxPath);
        }
        File sessionBase = new File(context.getFilesDir(), "minis-sessions/" + sessionId + "/" + subdir);
        if (slash < 0) {
            tail = "";
        } else {
            String strSubstring = rest.substring(slash + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            tail = strSubstring;
        }
        return tail.length() == 0 ? sessionBase : new File(sessionBase, tail);
    }

    public final File resolveHostPath(String linuxPath) {
        String mountPoint;
        Intrinsics.checkNotNullParameter(linuxPath, "linuxPath");
        Iterable $this$sortedByDescending$iv = bindMounts.keySet();
        List sorted = CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.openminis.app.sandbox.PRootKernel$resolveHostPath$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                String it = (String) t2;
                String it2 = (String) t;
                return ComparisonsKt.compareValues(Integer.valueOf(it.length()), Integer.valueOf(it2.length()));
            }
        });
        Iterator it = sorted.iterator();
        do {
            RootfsManager rootfsManager2 = null;
            if (it.hasNext()) {
                mountPoint = (String) it.next();
                if (Intrinsics.areEqual(linuxPath, mountPoint)) {
                    break;
                }
            } else {
                if (isPerSessionPath(linuxPath)) {
                    String sid = legacySessionId;
                    File filesDir = legacyFilesDir;
                    if (sid != null && filesDir != null) {
                        legacyResolveCount++;
                        String rest = StringsKt.removePrefix(linuxPath, (CharSequence) "/var/minis/");
                        Log.d(TAG, "legacy session resolve " + linuxPath + " -> session " + sid);
                        return new File(filesDir, "minis-sessions/" + sid + "/" + rest);
                    }
                }
                if (rootfsManager == null) {
                    return null;
                }
                String stripped = StringsKt.removePrefix(linuxPath, (CharSequence) "/");
                if (stripped.length() == 0) {
                    RootfsManager rootfsManager3 = rootfsManager;
                    if (rootfsManager3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                    } else {
                        rootfsManager2 = rootfsManager3;
                    }
                    return rootfsManager2.getRootfsDir();
                }
                RootfsManager rootfsManager4 = rootfsManager;
                if (rootfsManager4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootfsManager");
                } else {
                    rootfsManager2 = rootfsManager4;
                }
                return new File(rootfsManager2.getRootfsDir(), stripped);
            }
        } while (!StringsKt.startsWith$default(linuxPath, mountPoint + "/", false, 2, (Object) null));
        String str = bindMounts.get(mountPoint);
        Intrinsics.checkNotNull(str);
        String hostBase = str;
        String relativePath = StringsKt.removePrefix(StringsKt.removePrefix(linuxPath, (CharSequence) mountPoint), (CharSequence) "/");
        if (relativePath.length() == 0) {
            return new File(hostBase);
        }
        return new File(hostBase, relativePath);
    }

    private final void installHandlerStubs(File rootfsDir) {
        Object objM13175constructorimpl;
        File it = new File(rootfsDir, "usr/local/bin");
        it.mkdirs();
        int upgraded = 0;
        int upgraded2 = 0;
        int existed = 0;
        for (String name : NativeOffloadServer.INSTANCE.getRegisteredHandlers()) {
            File stub = new File(it, name);
            String want = HandlerStub.INSTANCE.content(name);
            if (stub.exists()) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    PRootKernel pRootKernel = this;
                    objM13175constructorimpl = Result.m13175constructorimpl(FilesKt.readText$default(stub, null, 1, null));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    objM13175constructorimpl = null;
                }
                String have = (String) objM13175constructorimpl;
                if (Intrinsics.areEqual(have, HandlerStub.LEGACY_CONTENT)) {
                    FilesKt.writeText$default(stub, want, null, 2, null);
                    stub.setExecutable(true, false);
                    upgraded++;
                } else {
                    upgraded2++;
                }
            } else {
                FilesKt.writeText$default(stub, want, null, 2, null);
                stub.setExecutable(true, false);
                existed++;
            }
        }
        Log.d(TAG, "installHandlerStubs dir=" + it.getAbsolutePath() + " created=" + existed + " upgraded=" + upgraded + " existed=" + upgraded2);
        installShellWrappers(it);
    }

    private final void installShellWrappers(File binDir) {
        File topWrapper = new File(binDir, "top");
        FilesKt.writeText$default(topWrapper, "#!/bin/sh\n# Auto-installed by MinisApp PRootKernel.\n# busybox top walks all of /proc and aborts on the first unreadable\n# entry under Android's procfs hidepid restrictions, and this build\n# of busybox doesn't accept `-p`. Emulate `top` with `ps` over the\n# PIDs we can actually inspect.\n\n# Parse a few common top-style flags so existing muscle memory works.\ndelay=2\niters=-1\nbatch=0\nwhile [ $# -gt 0 ]; do\n    case \"$1\" in\n        -d) delay=$2; shift 2;;\n        -n) iters=$2; shift 2;;\n        -b) batch=1; shift;;\n        -h|--help)\n            echo \"Usage: top [-b] [-n COUNT] [-d SECONDS]\"\n            exit 0;;\n        *) shift;;\n    esac\ndone\n\nsaved_stty=\"\"\non_exit() {\n    [ $batch -eq 0 ] && printf '\\033[?25h'\n    [ -n \"$saved_stty\" ] && stty \"$saved_stty\" 2>/dev/null\n}\ntrap on_exit INT TERM EXIT\n\nlist_readable_pids() {\n    for d in /proc/[0-9]*; do\n        [ -r \"$d/stat\" ] && printf '%s\\n' \"${d##*/}\"\n    done\n}\n\nrender_once() {\n    pids=$(list_readable_pids | tr '\\n' ',' | sed 's/,$//')\n    if [ -z \"$pids\" ]; then\n        echo \"top: no readable processes in /proc (Android sandbox)\"\n        return\n    fi\n    uptime_s=$(awk '{print int($1)}' /proc/uptime 2>/dev/null)\n    [ -z \"$uptime_s\" ] && uptime_s=0\n    days=$((uptime_s / 86400))\n    hours=$(((uptime_s % 86400) / 3600))\n    mins=$(((uptime_s % 3600) / 60))\n    visible=$(echo \"$pids\" | tr ',' '\\n' | wc -l)\n    printf 'top — up %dd %02d:%02d  visible processes: %d (own session only)\\n' \"$days\" \"$hours\" \"$mins\" \"$visible\"\n    printf '%s\\n' '  PID USER     STAT  RSS  PPID COMMAND'\n    /bin/busybox ps -o pid,user,stat,rss,ppid,comm 2>/dev/null \\\n        | awk -v pids=\",$pids,\" 'NR==1 {next} {if (index(pids,\",\"$1\",\")) print \"  \" $0}'\n}\n\nif [ $batch -eq 1 ]; then\n    count=0\n    while [ $iters -lt 0 ] || [ $count -lt $iters ]; do\n        render_once\n        count=$((count + 1))\n        [ $iters -ge 0 ] && [ $count -ge $iters ] && break\n        sleep \"$delay\"\n    done\n    exit 0\nfi\n\n# Interactive mode: clear screen + redraw each interval. Exits on\n# Ctrl+C OR when the user presses 'q' / 'Q'. We put the TTY into\n# raw, no-echo mode so single keypresses are read without Enter.\nif [ -t 0 ]; then\n    saved_stty=$(stty -g 2>/dev/null)\n    stty -echo -icanon min 0 time 0 2>/dev/null\nfi\nprintf '\\033[?25l'\ncount=0\nwhile [ $iters -lt 0 ] || [ $count -lt $iters ]; do\n    printf '\\033[H\\033[2J'\n    render_once\n    count=$((count + 1))\n    [ $iters -ge 0 ] && [ $count -ge $iters ] && break\n    # Sleep in small slices so 'q' is responsive within ~0.1s.\n    end=$(($(date +%s) + delay))\n    while [ $(date +%s) -lt $end ]; do\n        if [ -t 0 ]; then\n            ch=$(dd bs=1 count=1 2>/dev/null)\n            case \"$ch\" in q|Q) exit 0;; esac\n        fi\n        sleep 0.1\n    done\ndone\n", null, 2, null);
        topWrapper.setExecutable(true, false);
        Log.d(TAG, "installShellWrappers: /usr/local/bin/top installed");
    }

    private final void installMountWriteGuards(Context context, List<String> readOnlyLinuxPrefixes) {
        try {
            try {
                File rootfs = RootfsManager.INSTANCE.getInstance(context).getRootfsDir();
                File it = new File(rootfs, "usr/local/bin");
                it.mkdirs();
                List<String> guardedCmds = CollectionsKt.listOf((Object[]) new String[]{"touch", "tee", "cp", "mv", "mkdir", "rm", "rmdir", "ln", "dd"});
                File configFile = new File(rootfs, "var/minis/.mount-readonly-prefixes");
                if (readOnlyLinuxPrefixes.isEmpty()) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        PRootKernel pRootKernel = this;
                        Result.m13175constructorimpl(Boolean.valueOf(configFile.delete()));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    Iterator it2 = guardedCmds.iterator();
                    while (it2.hasNext()) {
                        File w = new File(it, (String) it2.next());
                        if (w.exists() && StringsKt.contains$default((CharSequence) FilesKt.readText$default(w, null, 1, null), (CharSequence) GUARD_MARKER, false, 2, (Object) null)) {
                            w.delete();
                        }
                    }
                    Log.i(TAG, "installMountWriteGuards: no read-only mounts, guards cleared");
                    return;
                }
                File parentFile = configFile.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FilesKt.writeText$default(configFile, CollectionsKt.joinToString$default(readOnlyLinuxPrefixes, StringUtils.LF, null, StringUtils.LF, 0, null, null, 58, null), null, 2, null);
                for (String name : guardedCmds) {
                    File wrapper = new File(it, name);
                    FilesKt.writeText$default(wrapper, StringsKt.trimMargin$default("#!/bin/sh\n                |# minis-mount-readonly-guard — reject writes into read-only mounted folders.\n                |# Auto-installed by MinisApp PRootKernel (T219-4).\n                |cfg=/var/minis/.mount-readonly-prefixes\n                |if [ -f \"$cfg\" ]; then\n                |    for arg in \"$@\"; do\n                |        case \"$arg\" in\n                |            -*) continue;;  # skip flags\n                |        esac\n                |        while IFS= read -r prefix; do\n                |            [ -z \"$prefix\" ] && continue\n                |            case \"$arg\" in\n                |                \"$prefix\"|\"$prefix\"/*)\n                |                    echo \"" + name + ": $arg: read-only mounted folder — writes are disabled (toggle in Settings → Mount External Folders)\" >&2\n                |                    exit 1;;\n                |            esac\n                |        done < \"$cfg\"\n                |    done\n                |fi\n                |exec /bin/busybox " + name + " \"$@\"\n                |", null, 1, null), null, 2, null);
                    wrapper.setExecutable(true, false);
                }
                Log.i(TAG, "installMountWriteGuards: installed for " + guardedCmds.size() + " cmds, readOnlyPrefixes=" + CollectionsKt.joinToString$default(readOnlyLinuxPrefixes, ",", null, null, 0, null, null, 62, null));
            } catch (Throwable th2) {
            }
        } catch (Throwable th3) {
        }
    }

    public final File getProotTmpDir$app_githubDebug(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File tmpDir = new File(context.getCacheDir(), "proot-tmp");
        tmpDir.mkdirs();
        return tmpDir;
    }
}
