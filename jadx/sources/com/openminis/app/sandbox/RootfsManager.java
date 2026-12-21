package com.openminis.app.sandbox;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.util.Log;
import com.mibot.core.observation.ObservationKt;
import com.omegabot.diag.OmegaDiagLog;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.data.repository.WebAppShortcutRepository;
import com.openminis.app.data.session.SessionStorage;
import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import com.openminis.app.ui.navigation.Routes;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.zip.GZIPInputStream;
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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.acra.ACRAConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: RootfsManager.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u000b\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u0000 R2\u00020\u0001:\u0002QRB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010\u001eJ\u000e\u0010!\u001a\u00020\"H\u0086@¢\u0006\u0002\u0010\u001eJ\u001a\u0010#\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010$\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010%J\u000e\u0010&\u001a\u00020'H\u0086@¢\u0006\u0002\u0010\u001eJ\u0016\u0010(\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010*J\u0010\u0010+\u001a\u00020'2\u0006\u0010,\u001a\u00020\u0007H\u0002J\u000e\u0010-\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020/J\u0006\u00100\u001a\u00020\u001cJ\u0010\u00101\u001a\u00020\u001c2\u0006\u00102\u001a\u00020/H\u0002J\u000e\u00103\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010\u001eJ\b\u00104\u001a\u00020\"H\u0002J\b\u00105\u001a\u00020\"H\u0002J\b\u00106\u001a\u00020\"H\u0002J\"\u00107\u001a\u00020\"2\u0006\u00108\u001a\u00020/2\u0006\u00109\u001a\u00020\u00072\b\b\u0002\u0010:\u001a\u00020/H\u0002J\u0010\u0010;\u001a\u00020\u000f2\u0006\u0010<\u001a\u00020/H\u0002J\u001d\u0010=\u001a\u00020\u001c2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\u0007H\u0000¢\u0006\u0002\bAJ%\u0010B\u001a\u00020/2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\"2\u0006\u0010F\u001a\u00020\"H\u0000¢\u0006\u0002\bGJ\u001d\u0010H\u001a\u00020\"2\u0006\u0010>\u001a\u00020?2\u0006\u0010I\u001a\u00020DH\u0000¢\u0006\u0002\bJJ\u001d\u0010K\u001a\u00020\u001c2\u0006\u0010>\u001a\u00020?2\u0006\u0010L\u001a\u00020'H\u0000¢\u0006\u0002\bMJ\u0010\u0010N\u001a\u00020/2\u0006\u0010O\u001a\u00020PH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010R\u0011\u0010\u001f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010\t¨\u0006S"}, d2 = {"Lcom/openminis/app/sandbox/RootfsManager;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "rootfsDir", "Ljava/io/File;", "getRootfsDir", "()Ljava/io/File;", "prootBinary", "getProotBinary", "archFile", "getArchFile", "isInstalled", "", "()Z", "_installState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/openminis/app/sandbox/RootfsInstallState;", "installState", "Lkotlinx/coroutines/flow/StateFlow;", "getInstallState", "()Lkotlinx/coroutines/flow/StateFlow;", "value", "cancelRequested", "getCancelRequested", "cancelInstall", "", "installIfNeeded", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "nativeLibDir", "getNativeLibDir", "installProotIfNeeded", "", "reset", "keepUserData", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRootfsSize", "", "restoreUserData", "backupDir", "(Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "calculateDirSize", "dir", "ensureSessionDirs", "sessionId", "", "refreshDns", "writeResolvConf", "content", "applyDefaultMountOverlay", "lockMcpCliLibReadOnly", "migrateSystemGitConfig", "removeExternallyManagedMarker", "copyAssetDir", "assetPath", "targetBase", "prefix", "isUnderBinDir", "relativePath", "extractTar", "input", "Ljava/io/InputStream;", "targetDir", "extractTar$app_githubDebug", "extractString", "header", "", "offset", "length", "extractString$app_githubDebug", "readFully", "buf", "readFully$app_githubDebug", "skipFully", "count", "skipFully$app_githubDebug", "friendlyError", "t", "", "ProgressInputStream", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RootfsManager {
    private static final String ARCH = "aarch64";
    private static final String DEFAULT_MOUNT_ASSET = "default_mount";
    private static final String PROOT_ASSET = "proot-aarch64";
    private static final String ROOTFS_ASSET = "alpine-minirootfs.tar.gz";
    private static final String ROOTFS_ASSET_TAR = "alpine-minirootfs.tar";
    private static final String TAG = "RootfsManager";
    private static volatile RootfsManager instance;
    private final MutableStateFlow<RootfsInstallState> _installState;
    private volatile boolean cancelRequested;
    private final Context context;
    private final StateFlow<RootfsInstallState> installState;
    private final File nativeLibDir;
    private final File prootBinary;
    private final File rootfsDir;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Set<String> VALID_CREATE_OBJECT = SetsKt.setOf((Object[]) new String[]{"link", "rename"});
    private static final List<String> BIN_DIR_PREFIXES = CollectionsKt.listOf((Object[]) new String[]{"/bin/", "/sbin/", "/usr/bin/", "/usr/sbin/", "/usr/local/bin/", "/usr/local/sbin/"});

    public /* synthetic */ RootfsManager(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    private RootfsManager(Context context) {
        this.context = context;
        this.rootfsDir = new File(this.context.getFilesDir(), "alpine-rootfs");
        this.prootBinary = new File(this.context.getApplicationInfo().nativeLibraryDir, "libproot.so");
        this._installState = StateFlowKt.MutableStateFlow(isInstalled() ? RootfsInstallState.Installed.INSTANCE : RootfsInstallState.Idle.INSTANCE);
        this.installState = FlowKt.asStateFlow(this._installState);
        this.nativeLibDir = new File(this.context.getApplicationInfo().nativeLibraryDir);
    }

    public final File getRootfsDir() {
        return this.rootfsDir;
    }

    public final File getProotBinary() {
        return this.prootBinary;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File getArchFile() {
        return new File(this.rootfsDir, ".arch");
    }

    public final boolean isInstalled() {
        return this.rootfsDir.exists() && getArchFile().exists() && Intrinsics.areEqual(StringsKt.trim((CharSequence) FilesKt.readText$default(getArchFile(), null, 1, null)).toString(), ARCH);
    }

    public final StateFlow<RootfsInstallState> getInstallState() {
        return this.installState;
    }

    public final boolean getCancelRequested() {
        return this.cancelRequested;
    }

    public final void cancelInstall() {
        this.cancelRequested = true;
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.RootfsManager$installIfNeeded$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RootfsManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.RootfsManager$installIfNeeded$2", f = "RootfsManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C16982 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C16982(Continuation<? super C16982> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C16982 c16982 = RootfsManager.this.new C16982(continuation);
            c16982.L$0 = obj;
            return c16982;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C16982) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:121:0x01a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:32:0x00ef A[Catch: all -> 0x0304, TRY_LEAVE, TryCatch #3 {all -> 0x0304, blocks: (B:11:0x0057, B:13:0x0073, B:14:0x007c, B:15:0x009e, B:17:0x00a5, B:23:0x00d4, B:26:0x00df, B:30:0x00e9, B:32:0x00ef, B:36:0x015f, B:38:0x0175, B:41:0x018a, B:42:0x0191, B:89:0x024b, B:90:0x028c, B:92:0x0292, B:93:0x02ba, B:55:0x01a0, B:56:0x01a3, B:58:0x01a5, B:60:0x01be, B:72:0x01d3, B:88:0x0248, B:101:0x0300, B:102:0x0303, B:67:0x01c9, B:68:0x01cc, B:22:0x00ca, B:19:0x00ae, B:73:0x01f4, B:75:0x0213, B:77:0x022e, B:87:0x0245, B:84:0x0237, B:85:0x023a, B:86:0x023b, B:33:0x0120, B:35:0x0159, B:48:0x0197, B:49:0x019a, B:98:0x02fd, B:52:0x019d), top: B:124:0x0057, inners: #5, #11, #12, #13, #14 }] */
        /* JADX WARN: Code duplicated, block: B:75:0x0213 A[Catch: all -> 0x02fb, TRY_LEAVE, TryCatch #11 {all -> 0x02fb, blocks: (B:73:0x01f4, B:75:0x0213, B:77:0x022e, B:87:0x0245, B:84:0x0237, B:85:0x023a, B:86:0x023b, B:76:0x021d, B:81:0x0234), top: B:139:0x01f4, outer: #3, inners: #7, #9 }] */
        /* JADX WARN: Code duplicated, block: B:86:0x023b A[Catch: all -> 0x02fb, TryCatch #11 {all -> 0x02fb, blocks: (B:73:0x01f4, B:75:0x0213, B:77:0x022e, B:87:0x0245, B:84:0x0237, B:85:0x023a, B:86:0x023b, B:76:0x021d, B:81:0x0234), top: B:139:0x01f4, outer: #3, inners: #7, #9 }] */
        /* JADX WARN: Code duplicated, block: B:92:0x0292 A[Catch: all -> 0x0304, LOOP:1: B:90:0x028c->B:92:0x0292, LOOP_END, TryCatch #3 {all -> 0x0304, blocks: (B:11:0x0057, B:13:0x0073, B:14:0x007c, B:15:0x009e, B:17:0x00a5, B:23:0x00d4, B:26:0x00df, B:30:0x00e9, B:32:0x00ef, B:36:0x015f, B:38:0x0175, B:41:0x018a, B:42:0x0191, B:89:0x024b, B:90:0x028c, B:92:0x0292, B:93:0x02ba, B:55:0x01a0, B:56:0x01a3, B:58:0x01a5, B:60:0x01be, B:72:0x01d3, B:88:0x0248, B:101:0x0300, B:102:0x0303, B:67:0x01c9, B:68:0x01cc, B:22:0x00ca, B:19:0x00ae, B:73:0x01f4, B:75:0x0213, B:77:0x022e, B:87:0x0245, B:84:0x0237, B:85:0x023a, B:86:0x023b, B:33:0x0120, B:35:0x0159, B:48:0x0197, B:49:0x019a, B:98:0x02fd, B:52:0x019d), top: B:124:0x0057, inners: #5, #11, #12, #13, #14 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object element$iv;
            String assetName;
            long assetTotal;
            InputStream inputStreamOpen;
            final RootfsManager rootfsManager;
            ProgressInputStream progressStream;
            GZIPInputStream gZIPInputStream;
            AssetFileDescriptor assetFileDescriptorOpenFd;
            FileInputStream fileInputStream;
            GZIPInputStream gZIPInputStream2;
            Object objM13175constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (RootfsManager.this.isInstalled()) {
                        Log.d(RootfsManager.TAG, "Rootfs already installed at " + RootfsManager.this.getRootfsDir());
                        RootfsManager.this._installState.setValue(RootfsInstallState.Installed.INSTANCE);
                        return Unit.INSTANCE;
                    }
                    RootfsManager.this.cancelRequested = false;
                    try {
                        RootfsManager.this._installState.setValue(RootfsInstallState.Preparing.INSTANCE);
                        Log.i(RootfsManager.TAG, "Installing Alpine rootfs...");
                        if (RootfsManager.this.getRootfsDir().exists()) {
                            FilesKt.deleteRecursively(RootfsManager.this.getRootfsDir());
                        }
                        RootfsManager.this.getRootfsDir().mkdirs();
                        Iterable $this$firstOrNull$iv = CollectionsKt.listOf((Object[]) new String[]{RootfsManager.ROOTFS_ASSET, RootfsManager.ROOTFS_ASSET_TAR});
                        RootfsManager rootfsManager2 = RootfsManager.this;
                        Iterator it = $this$firstOrNull$iv.iterator();
                        do {
                            if (it.hasNext()) {
                                element$iv = it.next();
                                String name = (String) element$iv;
                                try {
                                    Result.Companion companion = Result.INSTANCE;
                                    rootfsManager2.context.getAssets().open(name).close();
                                    objM13175constructorimpl = Result.m13175constructorimpl(Boxing.boxBoolean(true));
                                } catch (Throwable th) {
                                    Result.Companion companion2 = Result.INSTANCE;
                                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                }
                                Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                    objM13175constructorimpl = boolBoxBoolean;
                                }
                                break;
                            } else {
                                element$iv = null;
                            }
                            assetName = (String) element$iv;
                            if (assetName == null) {
                                RootfsDownloader rootfsDownloader = RootfsDownloader.INSTANCE;
                                Context context = RootfsManager.this.context;
                                final RootfsManager rootfsManager3 = RootfsManager.this;
                                Function0<Boolean> function0 = new Function0() { // from class: com.openminis.app.sandbox.RootfsManager$installIfNeeded$2$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Boolean.valueOf(rootfsManager3.getCancelRequested());
                                    }
                                };
                                final RootfsManager rootfsManager4 = RootfsManager.this;
                                File archive = rootfsDownloader.download(context, function0, new Function2() { // from class: com.openminis.app.sandbox.RootfsManager$installIfNeeded$2$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj2, Object obj3) {
                                        return RootfsManager.C16982.invokeSuspend$lambda$3(rootfsManager4, ((Float) obj2).floatValue(), (String) obj3);
                                    }
                                });
                                RootfsManager.this._installState.setValue(new RootfsInstallState.Extracting(0.0f));
                                fileInputStream = new FileInputStream(archive);
                                final RootfsManager rootfsManager5 = RootfsManager.this;
                                try {
                                    FileInputStream raw = fileInputStream;
                                    gZIPInputStream2 = new GZIPInputStream(new ProgressInputStream(rootfsManager5, raw, archive.length(), new Function1() { // from class: com.openminis.app.sandbox.RootfsManager$installIfNeeded$2$$ExternalSyntheticLambda2
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return RootfsManager.C16982.invokeSuspend$lambda$6$lambda$4(rootfsManager5, ((Float) obj2).floatValue());
                                        }
                                    }), 65536);
                                    try {
                                        GZIPInputStream it2 = gZIPInputStream2;
                                        rootfsManager5.extractTar$app_githubDebug(it2, rootfsManager5.getRootfsDir());
                                        Unit unit = Unit.INSTANCE;
                                        CloseableKt.closeFinally(gZIPInputStream2, null);
                                        Unit unit2 = Unit.INSTANCE;
                                        CloseableKt.closeFinally(fileInputStream, null);
                                        if (!new File(RootfsManager.this.getRootfsDir(), "bin/busybox").exists() && !new File(RootfsManager.this.getRootfsDir(), "bin/sh").exists()) {
                                            throw new IOException("解压后的 rootfs 不完整（缺少 /bin/sh），请重试“修复沙箱”");
                                        }
                                    } catch (Throwable th2) {
                                        try {
                                            throw th2;
                                        } catch (Throwable th3) {
                                            CloseableKt.closeFinally(gZIPInputStream2, th2);
                                            throw th3;
                                        }
                                    }
                                } catch (Throwable th4) {
                                    try {
                                        throw th4;
                                    } catch (Throwable th5) {
                                        CloseableKt.closeFinally(fileInputStream, th4);
                                        throw th5;
                                    }
                                }
                            } else {
                                try {
                                    assetFileDescriptorOpenFd = RootfsManager.this.context.getAssets().openFd(assetName);
                                    try {
                                        AssetFileDescriptor it3 = assetFileDescriptorOpenFd;
                                        long length = it3.getLength();
                                        CloseableKt.closeFinally(assetFileDescriptorOpenFd, null);
                                        assetTotal = length;
                                        RootfsManager.this._installState.setValue(new RootfsInstallState.Extracting(0.0f));
                                        inputStreamOpen = RootfsManager.this.context.getAssets().open(assetName);
                                        rootfsManager = RootfsManager.this;
                                        try {
                                            InputStream rawAsset = inputStreamOpen;
                                            Intrinsics.checkNotNull(rawAsset);
                                            progressStream = new ProgressInputStream(rootfsManager, rawAsset, assetTotal, new Function1() { // from class: com.openminis.app.sandbox.RootfsManager$installIfNeeded$2$$ExternalSyntheticLambda3
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj2) {
                                                    return RootfsManager.C16982.invokeSuspend$lambda$10$lambda$8(rootfsManager, ((Float) obj2).floatValue());
                                                }
                                            });
                                            if (StringsKt.endsWith$default(assetName, ".gz", false, 2, (Object) null)) {
                                                gZIPInputStream = new GZIPInputStream(progressStream);
                                                try {
                                                    GZIPInputStream gzipStream = gZIPInputStream;
                                                    rootfsManager.extractTar$app_githubDebug(gzipStream, rootfsManager.getRootfsDir());
                                                    Unit unit3 = Unit.INSTANCE;
                                                    CloseableKt.closeFinally(gZIPInputStream, null);
                                                } catch (Throwable th6) {
                                                    try {
                                                        throw th6;
                                                    } catch (Throwable th7) {
                                                        CloseableKt.closeFinally(gZIPInputStream, th6);
                                                        throw th7;
                                                    }
                                                }
                                            } else {
                                                rootfsManager.extractTar$app_githubDebug(progressStream, rootfsManager.getRootfsDir());
                                            }
                                            Unit unit4 = Unit.INSTANCE;
                                            CloseableKt.closeFinally(inputStreamOpen, null);
                                        } catch (Throwable th8) {
                                            try {
                                                throw th8;
                                            } catch (Throwable th9) {
                                                CloseableKt.closeFinally(inputStreamOpen, th8);
                                                throw th9;
                                            }
                                        }
                                    } catch (Throwable th10) {
                                        try {
                                            throw th10;
                                        } catch (Throwable th11) {
                                            CloseableKt.closeFinally(assetFileDescriptorOpenFd, th10);
                                            throw th11;
                                        }
                                    }
                                } catch (Exception e) {
                                    assetTotal = 0;
                                }
                            }
                            RootfsManager.this._installState.setValue(RootfsInstallState.Finalizing.INSTANCE);
                            FilesKt.writeText$default(RootfsManager.this.getArchFile(), RootfsManager.ARCH, null, 2, null);
                            List<String> minisSubdirs = CollectionsKt.listOf((Object[]) new String[]{"attachments", "offloads", "workspace", Routes.SKILLS, Routes.MEMORY, WebAppShortcutRepository.SCOPE_SHARED, "mounts"});
                            for (String subdir : minisSubdirs) {
                                new File(RootfsManager.this.getRootfsDir(), "var/minis/" + subdir).mkdirs();
                            }
                            new File(RootfsManager.this.getRootfsDir(), "opt/bin").mkdirs();
                            RootfsManager.this.refreshDns();
                            RootfsManager.this.context.getSharedPreferences("mirror_settings", 0).edit().putBoolean("rootfs.freshInstall", true).apply();
                            Log.i(RootfsManager.TAG, "Rootfs installation complete");
                            RootfsManager.this._installState.setValue(RootfsInstallState.Installed.INSTANCE);
                            return Unit.INSTANCE;
                        } while (!((Boolean) objM13175constructorimpl).booleanValue());
                        assetName = (String) element$iv;
                        if (assetName == null) {
                            RootfsDownloader rootfsDownloader2 = RootfsDownloader.INSTANCE;
                            Context context2 = RootfsManager.this.context;
                            final RootfsManager rootfsManager6 = RootfsManager.this;
                            Function0<Boolean> function1 = new Function0() { // from class: com.openminis.app.sandbox.RootfsManager$installIfNeeded$2$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Boolean.valueOf(rootfsManager6.getCancelRequested());
                                }
                            };
                            final RootfsManager rootfsManager7 = RootfsManager.this;
                            File archive2 = rootfsDownloader2.download(context2, function1, new Function2() { // from class: com.openminis.app.sandbox.RootfsManager$installIfNeeded$2$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj2, Object obj3) {
                                    return RootfsManager.C16982.invokeSuspend$lambda$3(rootfsManager7, ((Float) obj2).floatValue(), (String) obj3);
                                }
                            });
                            RootfsManager.this._installState.setValue(new RootfsInstallState.Extracting(0.0f));
                            fileInputStream = new FileInputStream(archive2);
                            final RootfsManager rootfsManager8 = RootfsManager.this;
                            FileInputStream raw2 = fileInputStream;
                            gZIPInputStream2 = new GZIPInputStream(new ProgressInputStream(rootfsManager8, raw2, archive2.length(), new Function1() { // from class: com.openminis.app.sandbox.RootfsManager$installIfNeeded$2$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return RootfsManager.C16982.invokeSuspend$lambda$6$lambda$4(rootfsManager8, ((Float) obj2).floatValue());
                                }
                            }), 65536);
                            GZIPInputStream it4 = gZIPInputStream2;
                            rootfsManager8.extractTar$app_githubDebug(it4, rootfsManager8.getRootfsDir());
                            Unit unit5 = Unit.INSTANCE;
                            CloseableKt.closeFinally(gZIPInputStream2, null);
                            Unit unit6 = Unit.INSTANCE;
                            CloseableKt.closeFinally(fileInputStream, null);
                            if (!new File(RootfsManager.this.getRootfsDir(), "bin/busybox").exists()) {
                                throw new IOException("解压后的 rootfs 不完整（缺少 /bin/sh），请重试“修复沙箱”");
                            }
                        } else {
                            assetFileDescriptorOpenFd = RootfsManager.this.context.getAssets().openFd(assetName);
                            AssetFileDescriptor it5 = assetFileDescriptorOpenFd;
                            long length2 = it5.getLength();
                            CloseableKt.closeFinally(assetFileDescriptorOpenFd, null);
                            assetTotal = length2;
                            RootfsManager.this._installState.setValue(new RootfsInstallState.Extracting(0.0f));
                            inputStreamOpen = RootfsManager.this.context.getAssets().open(assetName);
                            rootfsManager = RootfsManager.this;
                            InputStream rawAsset2 = inputStreamOpen;
                            Intrinsics.checkNotNull(rawAsset2);
                            progressStream = new ProgressInputStream(rootfsManager, rawAsset2, assetTotal, new Function1() { // from class: com.openminis.app.sandbox.RootfsManager$installIfNeeded$2$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return RootfsManager.C16982.invokeSuspend$lambda$10$lambda$8(rootfsManager, ((Float) obj2).floatValue());
                                }
                            });
                            if (StringsKt.endsWith$default(assetName, ".gz", false, 2, (Object) null)) {
                                gZIPInputStream = new GZIPInputStream(progressStream);
                                GZIPInputStream gzipStream2 = gZIPInputStream;
                                rootfsManager.extractTar$app_githubDebug(gzipStream2, rootfsManager.getRootfsDir());
                                Unit unit7 = Unit.INSTANCE;
                                CloseableKt.closeFinally(gZIPInputStream, null);
                            } else {
                                rootfsManager.extractTar$app_githubDebug(progressStream, rootfsManager.getRootfsDir());
                            }
                            Unit unit8 = Unit.INSTANCE;
                            CloseableKt.closeFinally(inputStreamOpen, null);
                        }
                        RootfsManager.this._installState.setValue(RootfsInstallState.Finalizing.INSTANCE);
                        FilesKt.writeText$default(RootfsManager.this.getArchFile(), RootfsManager.ARCH, null, 2, null);
                        List<String> minisSubdirs2 = CollectionsKt.listOf((Object[]) new String[]{"attachments", "offloads", "workspace", Routes.SKILLS, Routes.MEMORY, WebAppShortcutRepository.SCOPE_SHARED, "mounts"});
                        while (r6.hasNext()) {
                            new File(RootfsManager.this.getRootfsDir(), "var/minis/" + subdir).mkdirs();
                        }
                        new File(RootfsManager.this.getRootfsDir(), "opt/bin").mkdirs();
                        RootfsManager.this.refreshDns();
                        RootfsManager.this.context.getSharedPreferences("mirror_settings", 0).edit().putBoolean("rootfs.freshInstall", true).apply();
                        Log.i(RootfsManager.TAG, "Rootfs installation complete");
                        RootfsManager.this._installState.setValue(RootfsInstallState.Installed.INSTANCE);
                        return Unit.INSTANCE;
                    } catch (Throwable t) {
                        Log.e(RootfsManager.TAG, "Rootfs installation failed", t);
                        RootfsManager rootfsManager9 = RootfsManager.this;
                        try {
                            Result.Companion companion3 = Result.INSTANCE;
                            Result.m13175constructorimpl(Boxing.boxBoolean(rootfsManager9.getArchFile().delete()));
                        } catch (Throwable th12) {
                            Result.Companion companion4 = Result.INSTANCE;
                            Result.m13175constructorimpl(ResultKt.createFailure(th12));
                        }
                        RootfsManager.this._installState.setValue(new RootfsInstallState.Failed(Intrinsics.areEqual(t.getMessage(), RootfsDownloader.CANCELLED) ? "已取消安装。点“重试”继续（已下载的部分会断点续传）" : RootfsManager.this.friendlyError(t)));
                        RootfsManager rootfsManager10 = RootfsManager.this;
                        try {
                            Result.Companion companion5 = Result.INSTANCE;
                            OmegaDiagLog.INSTANCE.init(rootfsManager10.context);
                            OmegaDiagLog.INSTANCE.log("sandbox", "rootfs install failed: " + t.getClass().getSimpleName() + ": " + t.getMessage());
                            Result.m13175constructorimpl(Unit.INSTANCE);
                            throw t;
                        } catch (Throwable th13) {
                            Result.Companion companion6 = Result.INSTANCE;
                            Result.m13175constructorimpl(ResultKt.createFailure(th13));
                            throw t;
                        }
                    }
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$3(RootfsManager this$0, float frac, String host) {
            this$0._installState.setValue(new RootfsInstallState.Downloading(frac, host));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$6$lambda$4(RootfsManager this$0, float fraction) {
            this$0._installState.setValue(new RootfsInstallState.Extracting(fraction));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$10$lambda$8(RootfsManager this$0, float fraction) {
            this$0._installState.setValue(new RootfsInstallState.Extracting(fraction));
            return Unit.INSTANCE;
        }
    }

    public final Object installIfNeeded(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C16982(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final File getNativeLibDir() {
        return this.nativeLibDir;
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.RootfsManager$installProotIfNeeded$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RootfsManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.RootfsManager$installProotIfNeeded$2", f = "RootfsManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C16992 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
        int label;

        C16992(Continuation<? super C16992> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RootfsManager.this.new C16992(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
            return ((C16992) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (!RootfsManager.this.getProotBinary().exists() || !RootfsManager.this.getProotBinary().canExecute()) {
                        RootfsManager.this._installState.setValue(new RootfsInstallState.Failed("安装包缺少沙箱核心组件 PRoot（libproot.so），沙箱无法启动。请安装 OmegaBot 1.0.3 或更新版本的 APK。"));
                        throw new IllegalStateException("安装包缺少沙箱核心组件 PRoot（libproot.so），沙箱无法启动。请安装 OmegaBot 1.0.3 或更新版本的 APK。 [" + RootfsManager.this.getProotBinary() + "]");
                    }
                    return Boxing.boxInt(Log.d(RootfsManager.TAG, "PRoot binary available at " + RootfsManager.this.getProotBinary()));
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object installProotIfNeeded(Continuation<? super Integer> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C16992(null), continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.RootfsManager$reset$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RootfsManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Ljava/io/File;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.RootfsManager$reset$2", f = "RootfsManager.kt", i = {0}, l = {235}, m = "invokeSuspend", n = {"backupDir"}, s = {"L$0"})
    static final class C17002 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super File>, Object> {
        final /* synthetic */ boolean $keepUserData;
        Object L$0;
        int label;
        final /* synthetic */ RootfsManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17002(boolean z, RootfsManager rootfsManager, Continuation<? super C17002> continuation) {
            super(2, continuation);
            this.$keepUserData = z;
            this.this$0 = rootfsManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C17002(this.$keepUserData, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super File> continuation) {
            return ((C17002) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            File backupDir;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    File backupDir2 = null;
                    if (this.$keepUserData) {
                        File rootHome = new File(this.this$0.getRootfsDir(), "root");
                        if (rootHome.exists()) {
                            File backupDir3 = new File(this.this$0.context.getCacheDir(), "rootfs-backup-root");
                            FilesKt.deleteRecursively(backupDir3);
                            FilesKt.copyRecursively$default(rootHome, backupDir3, true, null, 4, null);
                            backupDir2 = backupDir3;
                        }
                    }
                    FilesKt.deleteRecursively(this.this$0.getRootfsDir());
                    this.L$0 = backupDir2;
                    this.label = 1;
                    if (this.this$0.installIfNeeded(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    backupDir = backupDir2;
                    break;
                    break;
                case 1:
                    backupDir = (File) this.L$0;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            if (backupDir != null && backupDir.exists()) {
                FilesKt.copyRecursively$default(backupDir, new File(this.this$0.getRootfsDir(), "root"), true, null, 4, null);
                FilesKt.deleteRecursively(backupDir);
            }
            return backupDir;
        }
    }

    public static /* synthetic */ Object reset$default(RootfsManager rootfsManager, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return rootfsManager.reset(z, continuation);
    }

    public final Object reset(boolean keepUserData, Continuation<? super File> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C17002(keepUserData, this, null), continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.RootfsManager$getRootfsSize$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RootfsManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.RootfsManager$getRootfsSize$2", f = "RootfsManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C16972 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {
        int label;

        C16972(Continuation<? super C16972> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RootfsManager.this.new C16972(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Long> continuation) {
            return ((C16972) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return !RootfsManager.this.getRootfsDir().exists() ? Boxing.boxLong(0L) : Boxing.boxLong(RootfsManager.this.calculateDirSize(RootfsManager.this.getRootfsDir()));
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object getRootfsSize(Continuation<? super Long> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C16972(null), continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.RootfsManager$restoreUserData$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RootfsManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.RootfsManager$restoreUserData$2", f = "RootfsManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C17012 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ File $backupDir;
        int label;
        final /* synthetic */ RootfsManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17012(File file, RootfsManager rootfsManager, Continuation<? super C17012> continuation) {
            super(2, continuation);
            this.$backupDir = file;
            this.this$0 = rootfsManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C17012(this.$backupDir, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C17012) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (!this.$backupDir.exists()) {
                        return Unit.INSTANCE;
                    }
                    File rootHome = new File(this.this$0.getRootfsDir(), "root");
                    rootHome.mkdirs();
                    FilesKt.copyRecursively$default(this.$backupDir, rootHome, true, null, 4, null);
                    FilesKt.deleteRecursively(this.$backupDir);
                    Log.i(RootfsManager.TAG, "User data restored from " + this.$backupDir);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object restoreUserData(File backupDir, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C17012(backupDir, this, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long calculateDirSize(File dir) {
        return SessionStorage.INSTANCE.directorySize(dir);
    }

    public final void ensureSessionDirs(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        File sessionBase = new File(this.context.getFilesDir(), "minis-sessions/" + sessionId);
        List<String> subdirs = CollectionsKt.listOf((Object[]) new String[]{"attachments", "offloads", "workspace", "browser"});
        for (String subdir : subdirs) {
            new File(sessionBase, subdir).mkdirs();
        }
    }

    public final void refreshDns() {
        if (this.rootfsDir.exists()) {
            ContainerDns.Plan plan = ContainerDns.INSTANCE.plan(this.context);
            if (plan instanceof ContainerDns.Plan.Custom) {
                Log.i(TAG, "[DNS] custom mode: " + CollectionsKt.joinToString$default(((ContainerDns.Plan.Custom) plan).getServers(), ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null));
                writeResolvConf(ContainerDns.INSTANCE.customResolvConf(((ContainerDns.Plan.Custom) plan).getServers()));
                return;
            }
            StringBuilder resolvConf = new StringBuilder();
            try {
                Object systemService = this.context.getSystemService("connectivity");
                ConnectivityManager cm = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
                Network network = cm != null ? cm.getActiveNetwork() : null;
                LinkProperties linkProps = network != null ? cm.getLinkProperties(network) : null;
                if (linkProps != null) {
                    String domains = linkProps.getDomains();
                    String str = domains;
                    if (!(str == null || StringsKt.isBlank(str))) {
                        resolvConf.append("search " + domains + StringUtils.LF);
                        Log.i(TAG, "[DNS] search domains: " + domains);
                    }
                    List<InetAddress> dnsServers = linkProps.getDnsServers();
                    Intrinsics.checkNotNullExpressionValue(dnsServers, "getDnsServers(...)");
                    if (!dnsServers.isEmpty()) {
                        for (InetAddress server : dnsServers) {
                            String addr = server.getHostAddress();
                            if (addr != null) {
                                resolvConf.append("nameserver " + addr + StringUtils.LF);
                                Log.i(TAG, "[DNS] system server: " + addr);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                Log.w(TAG, "[DNS] Failed to read system DNS: " + e.getMessage());
            }
            if (!StringsKt.contains$default((CharSequence) resolvConf, (CharSequence) "nameserver", false, 2, (Object) null)) {
                Log.i(TAG, "[DNS] no system DNS — using fallback: 8.8.8.8, 8.8.4.4");
                resolvConf.append("nameserver 8.8.8.8\n");
                resolvConf.append("nameserver 8.8.4.4\n");
            }
            String string = resolvConf.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            writeResolvConf(string);
        }
    }

    private final void writeResolvConf(String content) {
        try {
            File file = new File(this.rootfsDir, "etc/resolv.conf");
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FilesKt.writeText$default(file, content, null, 2, null);
            Log.i(TAG, "[DNS] resolv.conf updated:\n" + content);
        } catch (Exception e) {
            Log.e(TAG, "[DNS] Failed to write resolv.conf: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.RootfsManager$applyDefaultMountOverlay$2, reason: invalid class name */
    /* JADX INFO: compiled from: RootfsManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.RootfsManager$applyDefaultMountOverlay$2", f = "RootfsManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RootfsManager.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0050  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String[] list;
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (RootfsManager.this.getRootfsDir().exists()) {
                        RootfsManager.this.migrateSystemGitConfig();
                        try {
                            list = RootfsManager.this.context.getAssets().list(RootfsManager.DEFAULT_MOUNT_ASSET);
                        } catch (Throwable th) {
                            list = null;
                        }
                        if (list != null) {
                            z = list.length == 0;
                        }
                        if (z) {
                            Log.d(RootfsManager.TAG, "[DefaultMount] no default_mount assets found, skipping overlay");
                            return Unit.INSTANCE;
                        }
                        long startNs = System.nanoTime();
                        try {
                            int fileCount = RootfsManager.copyAssetDir$default(RootfsManager.this, RootfsManager.DEFAULT_MOUNT_ASSET, RootfsManager.this.getRootfsDir(), null, 4, null);
                            int markerRemoved = RootfsManager.this.removeExternallyManagedMarker();
                            int lockedCount = RootfsManager.this.lockMcpCliLibReadOnly();
                            double elapsedMs = (System.nanoTime() - startNs) / 1000000.0d;
                            String str = String.format("[DefaultMount] Done. " + fileCount + " file(s) overlaid, " + markerRemoved + " EXTERNALLY-MANAGED marker(s) removed, " + lockedCount + " minis-mcp-cli lib path(s) locked read-only in %.1fms", Arrays.copyOf(new Object[]{Boxing.boxDouble(elapsedMs)}, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            Log.i(RootfsManager.TAG, str);
                            return Unit.INSTANCE;
                        } catch (Throwable t) {
                            Log.w(RootfsManager.TAG, "[DefaultMount] overlay failed: " + t.getMessage(), t);
                            return Unit.INSTANCE;
                        }
                        break;
                    }
                    Log.d(RootfsManager.TAG, "[DefaultMount] rootfs missing, skipping overlay");
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object applyDefaultMountOverlay(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int lockMcpCliLibReadOnly() {
        File libDir = new File(this.rootfsDir, "usr/local/lib/minis-mcp-cli");
        if (!libDir.isDirectory()) {
            return 0;
        }
        int count = 0;
        for (File f : FilesKt.walkBottomUp(libDir)) {
            f.setWritable(false, false);
            f.setReadable(true, false);
            if (f.isDirectory()) {
                f.setExecutable(true, false);
            }
            count++;
        }
        return count;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int migrateSystemGitConfig() {
        return INSTANCE.migrateGitConfigFile$app_githubDebug(new File(this.rootfsDir, "etc/gitconfig"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int removeExternallyManagedMarker() {
        File usrLib = new File(this.rootfsDir, "usr/lib");
        File[] children = usrLib.listFiles();
        if (children == null) {
            return 0;
        }
        int removed = 0;
        for (File entry : children) {
            String name = entry.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (StringsKt.startsWith$default(name, "python3", false, 2, (Object) null)) {
                File marker = new File(entry, "EXTERNALLY-MANAGED");
                if (marker.exists() && marker.delete()) {
                    Log.i(TAG, "[DefaultMount] Removed EXTERNALLY-MANAGED from " + entry.getName());
                    removed++;
                }
            }
        }
        return removed;
    }

    static /* synthetic */ int copyAssetDir$default(RootfsManager rootfsManager, String str, File file, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "";
        }
        return rootfsManager.copyAssetDir(str, file, str2);
    }

    private final int copyAssetDir(String assetPath, File targetBase, String prefix) throws IOException {
        String[] entries = this.context.getAssets().list(assetPath);
        if (entries == null) {
            return 0;
        }
        if (entries.length == 0) {
            File dest = new File(targetBase, prefix);
            File parentFile = dest.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            File parentFile2 = dest.getParentFile();
            if (parentFile2 != null) {
                parentFile2.setWritable(true, true);
            }
            if (dest.exists()) {
                dest.setWritable(true, true);
            }
            InputStream inputStreamOpen = this.context.getAssets().open(assetPath);
            try {
                InputStream input = inputStreamOpen;
                FileOutputStream fileOutputStream = new FileOutputStream(dest);
                try {
                    FileOutputStream out = fileOutputStream;
                    Intrinsics.checkNotNull(input);
                    ByteStreamsKt.copyTo$default(input, out, 0, 2, null);
                    CloseableKt.closeFinally(fileOutputStream, null);
                    CloseableKt.closeFinally(inputStreamOpen, null);
                    if (!isUnderBinDir(prefix)) {
                        return 1;
                    }
                    dest.setExecutable(true, false);
                    return 1;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(fileOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.closeFinally(inputStreamOpen, th3);
                    throw th4;
                }
            }
        }
        int count = 0;
        for (String name : entries) {
            String childAsset = assetPath + "/" + name;
            String childPrefix = prefix.length() == 0 ? name : prefix + "/" + name;
            Intrinsics.checkNotNull(childPrefix);
            count += copyAssetDir(childAsset, targetBase, childPrefix);
        }
        return count;
    }

    private final boolean isUnderBinDir(String relativePath) {
        String normalized = "/" + relativePath;
        Iterable $this$any$iv = BIN_DIR_PREFIXES;
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String it = (String) element$iv;
            if (StringsKt.startsWith$default(normalized, it, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:80:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f3  */
    public final void extractTar$app_githubDebug(InputStream input, File targetDir) throws IOException {
        boolean z;
        Throwable th;
        int remainder;
        targetDir = targetDir;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(targetDir, "targetDir");
        int i = 512;
        byte[] header = new byte[512];
        while (bytesRead >= i) {
            byte[] $this$all$iv = header;
            int length = $this$all$iv.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    byte element$iv = $this$all$iv[i2];
                    byte it = element$iv == 0 ? (byte) 1 : (byte) 0;
                    if (it == 0) {
                        z = false;
                    } else {
                        i2++;
                    }
                } else {
                    z = true;
                }
            }
            if (z) {
                return;
            }
            String name = extractString$app_githubDebug(header, 0, 100);
            String modeOctal = extractString$app_githubDebug(header, 100, 8);
            String sizeOctal = extractString$app_githubDebug(header, ConfigOffloadHandler.EXIT_TIMEOUT, 12);
            char typeFlag = (char) header[156];
            String linkName = extractString$app_githubDebug(header, 157, 100);
            Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) modeOctal).toString(), 8);
            int mode = intOrNull != null ? intOrNull.intValue() : 0;
            String prefix = extractString$app_githubDebug(header, TarConstants.XSTAR_PREFIX_OFFSET, TarConstants.PREFIXLEN);
            String fullName = prefix.length() > 0 ? prefix + "/" + name : name;
            if (fullName.length() == 0) {
                return;
            }
            Long longOrNull = StringsKt.toLongOrNull(StringsKt.trim((CharSequence) sizeOctal).toString(), 8);
            long size = longOrNull != null ? longOrNull.longValue() : 0L;
            File outFile = new File(targetDir, fullName);
            switch (typeFlag) {
                case 0:
                case '0':
                    File parentFile = outFile.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(outFile);
                    try {
                        FileOutputStream output = fileOutputStream;
                        long remaining = size;
                        byte[] buf = new byte[8192];
                        byte[] header2 = header;
                        long remaining2 = remaining;
                        while (remaining2 > 0) {
                            try {
                                String modeOctal2 = modeOctal;
                                String fullName2 = fullName;
                                try {
                                    int toRead = (int) Math.min(buf.length, remaining2);
                                    int n = input.read(buf, 0, toRead);
                                    if (n < 0) {
                                        Unit unit = Unit.INSTANCE;
                                        CloseableKt.closeFinally(fileOutputStream, null);
                                        if ((mode & 73) != 0) {
                                            outFile.setExecutable(true, false);
                                        }
                                        remainder = (int) (size % ((long) 512));
                                        if (remainder != 0) {
                                            skipFully$app_githubDebug(input, 512 - remainder);
                                        }
                                        header = header2;
                                        i = 512;
                                        continue;
                                    } else {
                                        output.write(buf, 0, n);
                                        remaining2 -= (long) n;
                                        modeOctal = modeOctal2;
                                        fullName = fullName2;
                                        buf = buf;
                                    }
                                    break;
                                } catch (Throwable th2) {
                                    th = th2;
                                    try {
                                        throw th;
                                    } catch (Throwable th3) {
                                        CloseableKt.closeFinally(fileOutputStream, th);
                                        throw th3;
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        }
                        Unit unit2 = Unit.INSTANCE;
                        CloseableKt.closeFinally(fileOutputStream, null);
                        if ((mode & 73) != 0) {
                            outFile.setExecutable(true, false);
                        }
                        remainder = (int) (size % ((long) 512));
                        if (remainder != 0) {
                            skipFully$app_githubDebug(input, 512 - remainder);
                        }
                        header = header2;
                        i = 512;
                        continue;
                    } catch (Throwable th5) {
                        th = th5;
                    }
                    break;
                case '1':
                    File parentFile2 = outFile.getParentFile();
                    if (parentFile2 != null) {
                        parentFile2.mkdirs();
                    }
                    File linkTarget = new File(targetDir, linkName);
                    if (linkTarget.exists()) {
                        FilesKt.copyTo$default(linkTarget, outFile, true, 0, 4, null);
                    }
                    break;
                case '2':
                    File parentFile3 = outFile.getParentFile();
                    if (parentFile3 != null) {
                        parentFile3.mkdirs();
                    }
                    try {
                        try {
                            Files.createSymbolicLink(outFile.toPath(), Paths.get(linkName, new String[0]), new FileAttribute[0]);
                        } catch (Exception e) {
                            Integer.valueOf(Log.w(TAG, "Failed to create symlink: " + fullName + " -> " + linkName));
                        }
                        break;
                    } catch (Exception e2) {
                    }
                    break;
                case '5':
                case 'D':
                    outFile.mkdirs();
                    break;
            }
            if (typeFlag == '0' || typeFlag == 0 || size <= 0) {
                i = 512;
                header = header;
            } else {
                long j = 512;
                long blocks = ((size + ((long) 511)) / j) * j;
                skipFully$app_githubDebug(input, blocks);
                i = 512;
                header = header;
            }
        }
    }

    public final String extractString$app_githubDebug(byte[] header, int offset, int length) {
        Intrinsics.checkNotNullParameter(header, "header");
        int end = Math.min(offset + length, header.length);
        int actualEnd = offset;
        for (int i = offset; i < end && header[i] != 0; i++) {
            actualEnd = i + 1;
        }
        int i2 = actualEnd - offset;
        Charset charsetForName = Charset.forName(ACRAConstants.UTF8);
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
        return new String(header, offset, i2, charsetForName);
    }

    public final int readFully$app_githubDebug(InputStream input, byte[] buf) throws IOException {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(buf, "buf");
        int offset = 0;
        while (offset < buf.length) {
            int n = input.read(buf, offset, buf.length - offset);
            if (n < 0) {
                return offset;
            }
            offset += n;
        }
        return offset;
    }

    public final void skipFully$app_githubDebug(InputStream input, long count) throws IOException {
        Intrinsics.checkNotNullParameter(input, "input");
        long remaining = count;
        byte[] buf = new byte[8192];
        while (remaining > 0) {
            int toRead = (int) Math.min(buf.length, remaining);
            int n = input.read(buf, 0, toRead);
            if (n >= 0) {
                remaining -= (long) n;
            } else {
                return;
            }
        }
    }

    /* JADX INFO: compiled from: RootfsManager.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0002J\b\u0010\u000e\u001a\u00020\u0010H\u0016J \u0010\u000e\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0010H\u0016J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005H\u0016J\b\u0010\u0017\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/sandbox/RootfsManager$ProgressInputStream;", "Ljava/io/FilterInputStream;", "inner", "Ljava/io/InputStream;", "total", "", "onProgress", "Lkotlin/Function1;", "", "", "<init>", "(Lcom/openminis/app/sandbox/RootfsManager;Ljava/io/InputStream;JLkotlin/jvm/functions/Function1;)V", "cancelCheck", "", "read", "lastReportedPercent", "", "b", "", "off", "len", "skip", "n", "publish", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private final class ProgressInputStream extends FilterInputStream {
        private int lastReportedPercent;
        private final Function1<Float, Unit> onProgress;
        private long read;
        final /* synthetic */ RootfsManager this$0;
        private final long total;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ProgressInputStream(RootfsManager this$0, InputStream inner, long total, Function1<? super Float, Unit> onProgress) {
            super(inner);
            Intrinsics.checkNotNullParameter(inner, "inner");
            Intrinsics.checkNotNullParameter(onProgress, "onProgress");
            this.this$0 = this$0;
            this.total = total;
            this.onProgress = onProgress;
            this.lastReportedPercent = -1;
        }

        private final boolean cancelCheck() {
            return this.this$0.getCancelRequested();
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            int b = super.read();
            if (b >= 0) {
                this.read++;
                publish();
            }
            return b;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] b, int off, int len) throws IOException {
            Intrinsics.checkNotNullParameter(b, "b");
            int n = super.read(b, off, len);
            if (n > 0) {
                this.read += (long) n;
                publish();
            }
            return n;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public long skip(long n) throws IOException {
            long skipped = super.skip(n);
            if (skipped > 0) {
                this.read += skipped;
                publish();
            }
            return skipped;
        }

        private final void publish() throws IOException {
            int pct;
            if (cancelCheck()) {
                throw new IOException(RootfsDownloader.CANCELLED);
            }
            if (this.total > 0 && (pct = RangesKt.coerceIn((int) ((this.read * ((long) 100)) / this.total), 0, 99)) != this.lastReportedPercent) {
                this.lastReportedPercent = pct;
                this.onProgress.invoke(Float.valueOf(pct / 100.0f));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String friendlyError(Throwable t) {
        String m = t.getMessage();
        if (m == null) {
            m = "";
        }
        if (!(t instanceof UnknownHostException)) {
            boolean z = false;
            if (!StringsKt.contains$default((CharSequence) m, (CharSequence) "Unable to resolve host", false, 2, (Object) null)) {
                if (t instanceof SocketTimeoutException) {
                    return "下载沙箱超时，请换个网络后点“修复沙箱”";
                }
                if (StringsKt.contains((CharSequence) m, (CharSequence) "ENOSPC", true) || StringsKt.contains((CharSequence) m, (CharSequence) "No space", true)) {
                    return "手机存储空间不足，清理后点“修复沙箱”";
                }
                if (!StringsKt.isBlank(m)) {
                    CharSequence $this$any$iv = m;
                    for (int i = 0; i < $this$any$iv.length(); i++) {
                        char element$iv = $this$any$iv.charAt(i);
                        char it = element$iv > 11904 ? (char) 1 : (char) 0;
                        if (it != 0) {
                            z = true;
                            break;
                        }
                    }
                    if (z) {
                        return m;
                    }
                }
                return "沙箱安装失败：" + t.getClass().getSimpleName() + (StringsKt.isBlank(m) ? "" : "：" + m);
            }
        }
        return "下载沙箱失败：无法解析域名，请检查网络后点“修复沙箱”";
    }

    /* JADX INFO: compiled from: RootfsManager.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\nJ!\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\f2\u0006\u0010\r\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u000eJ\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u000e\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/openminis/app/sandbox/RootfsManager$Companion;", "", "<init>", "()V", "TAG", "", "migrateGitConfigFile", "", "file", "Ljava/io/File;", "migrateGitConfigFile$app_githubDebug", "migrateGitConfigText", "Lkotlin/Pair;", "text", "migrateGitConfigText$app_githubDebug", "VALID_CREATE_OBJECT", "", "gitConfigValue", "raw", "hasEquals", "", "ARCH", "ROOTFS_ASSET", "ROOTFS_ASSET_TAR", "PROOT_ASSET", "DEFAULT_MOUNT_ASSET", "BIN_DIR_PREFIXES", "", "instance", "Lcom/openminis/app/sandbox/RootfsManager;", "getInstance", "context", "Landroid/content/Context;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int migrateGitConfigFile$app_githubDebug(File file) {
            Intrinsics.checkNotNullParameter(file, "file");
            if (!file.isFile()) {
                return 0;
            }
            try {
                Pair<String, Integer> pairMigrateGitConfigText$app_githubDebug = migrateGitConfigText$app_githubDebug(FilesKt.readText$default(file, null, 1, null));
                String migrated = pairMigrateGitConfigText$app_githubDebug.component1();
                int removed = pairMigrateGitConfigText$app_githubDebug.component2().intValue();
                if (removed > 0) {
                    File tmp = new File(file.getParentFile(), file.getName() + ".minis-tmp");
                    FilesKt.writeText$default(tmp, migrated, null, 2, null);
                    if (!tmp.renameTo(file)) {
                        FilesKt.writeText$default(file, migrated, null, 2, null);
                        tmp.delete();
                    }
                    Log.i(RootfsManager.TAG, "[GitConfigMigration] removed " + removed + " invalid core.createObject line(s) from /etc/gitconfig");
                }
                return removed;
            } catch (Throwable t) {
                Log.w(RootfsManager.TAG, "[GitConfigMigration] failed: " + t.getMessage());
                return 0;
            }
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0081  */
        public final Pair<String, Integer> migrateGitConfigText$app_githubDebug(String text) {
            Object[] objArr;
            MatchResult matchResultFind$default;
            Intrinsics.checkNotNullParameter(text, "text");
            boolean z = true;
            int i = 0;
            List<String> listSplit$default = StringsKt.split$default((CharSequence) text, new String[]{StringUtils.LF}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(listSplit$default.size());
            Object[] objArr2 = null;
            int i2 = 0;
            Regex regex = new Regex("^\\s*\\[\\s*([A-Za-z0-9.-]+)(\\s+\"[^\"]*\")?\\s*]\\s*([#;].*)?$");
            Regex regex2 = new Regex("^\\s*createobject\\s*(=(.*))?$", RegexOption.IGNORE_CASE);
            for (String str : listSplit$default) {
                String strRemoveSuffix = StringsKt.removeSuffix(str, (CharSequence) StringUtils.CR);
                MatchResult matchResultFind$default2 = Regex.find$default(regex, strRemoveSuffix, i, 2, null);
                if (matchResultFind$default2 != null) {
                    if (!StringsKt.equals(matchResultFind$default2.getGroupValues().get(z ? 1 : 0), ObservationKt.CORE_SOURCE, z)) {
                        objArr = null;
                    } else if ((matchResultFind$default2.getGroupValues().get(2).length() == 0 ? z ? 1 : 0 : null) != null) {
                        objArr = z ? 1 : 0;
                    } else {
                        objArr = null;
                    }
                    objArr2 = objArr;
                    arrayList.add(str);
                    i = 0;
                } else if (objArr2 == null || (matchResultFind$default = Regex.find$default(regex2, strRemoveSuffix, 0, 2, null)) == null) {
                    arrayList.add(str);
                    z = true;
                    i = 0;
                } else if (!CollectionsKt.contains(RootfsManager.VALID_CREATE_OBJECT, gitConfigValue(matchResultFind$default.getGroupValues().get(2), matchResultFind$default.getGroupValues().get(1).length() > 0))) {
                    i2++;
                    z = true;
                    i = 0;
                } else {
                    arrayList.add(str);
                    z = true;
                    i = 0;
                }
            }
            return TuplesKt.to(i2 == 0 ? text : CollectionsKt.joinToString$default(arrayList, StringUtils.LF, null, null, 0, null, null, 62, null), Integer.valueOf(i2));
        }

        private final String gitConfigValue(String raw, boolean hasEquals) {
            if (!hasEquals) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            boolean quoted = false;
            int length = raw.length();
            for (int i = 0; i < length; i++) {
                char c = raw.charAt(i);
                if (c != '\"') {
                    if (!quoted && (c == '#' || c == ';')) {
                        break;
                    }
                    sb.append(c);
                } else {
                    quoted = !quoted;
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return StringsKt.trim((CharSequence) string).toString();
        }

        public final RootfsManager getInstance(Context context) {
            RootfsManager it;
            Intrinsics.checkNotNullParameter(context, "context");
            RootfsManager rootfsManager = RootfsManager.instance;
            if (rootfsManager != null) {
                return rootfsManager;
            }
            synchronized (this) {
                it = RootfsManager.instance;
                if (it == null) {
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    it = new RootfsManager(applicationContext, null);
                    Companion companion = RootfsManager.INSTANCE;
                    RootfsManager.instance = it;
                }
            }
            return it;
        }
    }
}
