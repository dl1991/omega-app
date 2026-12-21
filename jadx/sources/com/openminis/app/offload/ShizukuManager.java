package com.openminis.app.offload;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.data.model.VoiceRole;
import com.openminis.app.logging.AppLogger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ShizukuManager.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003./0B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0014J\u0006\u0010\u0018\u001a\u00020\u0007J\u0006\u0010\u0019\u001a\u00020\u0007J\u0006\u0010\u001a\u001a\u00020\u0007J\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u001c\u001a\u00020\u0007J\u000e\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\tJ\u000e\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\tJ\u0016\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u0005JA\u0010!\u001a\u00020\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050$2\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010$2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010'\u001a\u00020(¢\u0006\u0002\u0010)J\u0006\u0010*\u001a\u00020+J\u0010\u0010,\u001a\u00020\u00142\u0006\u0010-\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u00061"}, d2 = {"Lcom/openminis/app/offload/ShizukuManager;", "", "<init>", "()V", "TAG", "", "initialized", "", "appContext", "Landroid/content/Context;", "backend", "Lcom/openminis/app/offload/ShizukuBackend;", "_snapshot", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/openminis/app/offload/ShizukuManager$Snapshot;", "snapshot", "Lkotlinx/coroutines/flow/StateFlow;", "getSnapshot", "()Lkotlinx/coroutines/flow/StateFlow;", "init", "", KnowledgeIndex.APP, "Landroid/app/Application;", "refresh", "isReady", "isInstalled", "isSui", "installedManagerPackage", "requestPermission", "openShizukuApp", "context", "openInstallPage", ImagesContract.URL, "runProcess", "Lcom/openminis/app/offload/ShizukuManager$ProcessResult;", "argv", "", "env", "cwd", "timeoutMs", "", "([Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;J)Lcom/openminis/app/offload/ShizukuManager$ProcessResult;", "deviceSdk", "", "recompute", HelperHandoff.KEY_REASON, "State", "Snapshot", "ProcessResult", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShizukuManager {
    private static final String TAG = "ShizukuManager";
    private static volatile Context appContext;
    private static ShizukuBackend backend;
    private static volatile boolean initialized;
    public static final ShizukuManager INSTANCE = new ShizukuManager();
    private static final MutableStateFlow<Snapshot> _snapshot = StateFlowKt.MutableStateFlow(new Snapshot(State.NOT_INSTALLED, 0, 0, false, 14, null));
    private static final StateFlow<Snapshot> snapshot = FlowKt.asStateFlow(_snapshot);
    public static final int $stable = 8;

    private ShizukuManager() {
    }

    /* JADX INFO: compiled from: ShizukuManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/offload/ShizukuManager$State;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_INSTALLED", "NOT_RUNNING", "NEED_PERMISSION", "READY", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum State {
        NOT_INSTALLED,
        NOT_RUNNING,
        NEED_PERMISSION,
        READY;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ShizukuManager.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/offload/ShizukuManager$Snapshot;", "", "state", "Lcom/openminis/app/offload/ShizukuManager$State;", "version", "", HelperHandoff.KEY_UID, "isSui", "", "<init>", "(Lcom/openminis/app/offload/ShizukuManager$State;IIZ)V", "getState", "()Lcom/openminis/app/offload/ShizukuManager$State;", "getVersion", "()I", "getUid", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Snapshot {
        public static final int $stable = 0;
        private final boolean isSui;
        private final State state;
        private final int uid;
        private final int version;

        public static /* synthetic */ Snapshot copy$default(Snapshot snapshot, State state, int i, int i2, boolean z, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                state = snapshot.state;
            }
            if ((i3 & 2) != 0) {
                i = snapshot.version;
            }
            if ((i3 & 4) != 0) {
                i2 = snapshot.uid;
            }
            if ((i3 & 8) != 0) {
                z = snapshot.isSui;
            }
            return snapshot.copy(state, i, i2, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final State getState() {
            return this.state;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getVersion() {
            return this.version;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getUid() {
            return this.uid;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsSui() {
            return this.isSui;
        }

        public final Snapshot copy(State state, int version, int uid, boolean isSui) {
            Intrinsics.checkNotNullParameter(state, "state");
            return new Snapshot(state, version, uid, isSui);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Snapshot)) {
                return false;
            }
            Snapshot snapshot = (Snapshot) other;
            return this.state == snapshot.state && this.version == snapshot.version && this.uid == snapshot.uid && this.isSui == snapshot.isSui;
        }

        public int hashCode() {
            return (((((this.state.hashCode() * 31) + Integer.hashCode(this.version)) * 31) + Integer.hashCode(this.uid)) * 31) + Boolean.hashCode(this.isSui);
        }

        public String toString() {
            return "Snapshot(state=" + this.state + ", version=" + this.version + ", uid=" + this.uid + ", isSui=" + this.isSui + ")";
        }

        public Snapshot(State state, int version, int uid, boolean isSui) {
            Intrinsics.checkNotNullParameter(state, "state");
            this.state = state;
            this.version = version;
            this.uid = uid;
            this.isSui = isSui;
        }

        public /* synthetic */ Snapshot(State state, int i, int i2, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(state, (i3 & 2) != 0 ? -1 : i, (i3 & 4) != 0 ? -1 : i2, (i3 & 8) != 0 ? false : z);
        }

        public final State getState() {
            return this.state;
        }

        public final int getVersion() {
            return this.version;
        }

        public final int getUid() {
            return this.uid;
        }

        public final boolean isSui() {
            return this.isSui;
        }
    }

    /* JADX INFO: compiled from: ShizukuManager.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/offload/ShizukuManager$ProcessResult;", "", "exitCode", "", "stdout", "", "stderr", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getExitCode", "()I", "getStdout", "()Ljava/lang/String;", "getStderr", "combined", "getCombined", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ProcessResult {
        public static final int $stable = 0;
        private final int exitCode;
        private final String stderr;
        private final String stdout;

        public static /* synthetic */ ProcessResult copy$default(ProcessResult processResult, int i, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = processResult.exitCode;
            }
            if ((i2 & 2) != 0) {
                str = processResult.stdout;
            }
            if ((i2 & 4) != 0) {
                str2 = processResult.stderr;
            }
            return processResult.copy(i, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getExitCode() {
            return this.exitCode;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getStdout() {
            return this.stdout;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getStderr() {
            return this.stderr;
        }

        public final ProcessResult copy(int exitCode, String stdout, String stderr) {
            Intrinsics.checkNotNullParameter(stdout, "stdout");
            Intrinsics.checkNotNullParameter(stderr, "stderr");
            return new ProcessResult(exitCode, stdout, stderr);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProcessResult)) {
                return false;
            }
            ProcessResult processResult = (ProcessResult) other;
            return this.exitCode == processResult.exitCode && Intrinsics.areEqual(this.stdout, processResult.stdout) && Intrinsics.areEqual(this.stderr, processResult.stderr);
        }

        public int hashCode() {
            return (((Integer.hashCode(this.exitCode) * 31) + this.stdout.hashCode()) * 31) + this.stderr.hashCode();
        }

        public String toString() {
            return "ProcessResult(exitCode=" + this.exitCode + ", stdout=" + this.stdout + ", stderr=" + this.stderr + ")";
        }

        public ProcessResult(int exitCode, String stdout, String stderr) {
            Intrinsics.checkNotNullParameter(stdout, "stdout");
            Intrinsics.checkNotNullParameter(stderr, "stderr");
            this.exitCode = exitCode;
            this.stdout = stdout;
            this.stderr = stderr;
        }

        public final int getExitCode() {
            return this.exitCode;
        }

        public final String getStdout() {
            return this.stdout;
        }

        public final String getStderr() {
            return this.stderr;
        }

        public final String getCombined() {
            if (this.stderr.length() == 0) {
                return this.stdout;
            }
            return StringsKt.trimEnd((CharSequence) (this.stdout + StringUtils.LF + this.stderr)).toString();
        }
    }

    public final StateFlow<Snapshot> getSnapshot() {
        return snapshot;
    }

    public final void init(Application app) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(app, "app");
        if (initialized) {
            return;
        }
        initialized = true;
        appContext = app.getApplicationContext();
        Context applicationContext = app.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        ShizukuBackend b = new ShizukuBackend(applicationContext);
        final ShizukuManager $this$init_u24lambda_u243_u24lambda_u241 = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            b.registerListeners(new Function0() { // from class: com.openminis.app.offload.ShizukuManager$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ShizukuManager.init$lambda$3$lambda$1$lambda$0(this.f$0);
                }
            });
            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            AppLogger.INSTANCE.warning(TAG, "registerListeners failed: " + it.getMessage());
        }
        backend = b;
        recompute("init");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit init$lambda$3$lambda$1$lambda$0(ShizukuManager $this_runCatching) {
        $this_runCatching.recompute(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        return Unit.INSTANCE;
    }

    public final void refresh() {
        recompute("manual-refresh");
    }

    public final boolean isReady() {
        return _snapshot.getValue().getState() == State.READY;
    }

    public final boolean isInstalled() {
        ShizukuBackend shizukuBackend = backend;
        return shizukuBackend != null && shizukuBackend.isInstalled();
    }

    public final boolean isSui() {
        return _snapshot.getValue().isSui();
    }

    public final String installedManagerPackage() {
        ShizukuBackend shizukuBackend = backend;
        if (shizukuBackend != null) {
            return shizukuBackend.installedManagerPackage();
        }
        return null;
    }

    public final boolean requestPermission() {
        ShizukuBackend b = backend;
        if (b == null || !b.isBinderAlive()) {
            return false;
        }
        b.requestPermission();
        return true;
    }

    public final void openShizukuApp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ShizukuBackend shizukuBackend = backend;
        if (shizukuBackend != null) {
            shizukuBackend.openManagerApp(context);
        }
    }

    public final void openInstallPage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ShizukuBackend shizukuBackend = backend;
        if (shizukuBackend != null) {
            shizukuBackend.openInstallPage(context, ShizukuBackend.SHIZUKU_GITHUB_URL);
        }
    }

    public final void openInstallPage(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        ShizukuBackend shizukuBackend = backend;
        if (shizukuBackend != null) {
            shizukuBackend.openInstallPage(context, url);
        }
    }

    public final ProcessResult runProcess(String[] argv, String[] env, String cwd, long timeoutMs) {
        Intrinsics.checkNotNullParameter(argv, "argv");
        if (!isReady()) {
            return new ProcessResult(126, "", "shizuku not ready (state=" + _snapshot.getValue().getState() + ")");
        }
        ShizukuBackend shizukuBackend = backend;
        Intrinsics.checkNotNull(shizukuBackend);
        return shizukuBackend.runProcess(argv, env, cwd, timeoutMs);
    }

    public final int deviceSdk() {
        return Build.VERSION.SDK_INT;
    }

    private final void recompute(String reason) {
        String provider;
        ShizukuBackend b = backend;
        if (b == null) {
            _snapshot.setValue(new Snapshot(State.NOT_INSTALLED, 0, 0, false, 14, null));
            return;
        }
        Snapshot snap = b.snapshot();
        Snapshot prev = _snapshot.getValue();
        _snapshot.setValue(snap);
        if (snap.getState() != prev.getState() || snap.getVersion() != prev.getVersion() || snap.getUid() != prev.getUid() || snap.isSui() != prev.isSui()) {
            if (snap.isSui()) {
                provider = "sui";
            } else {
                provider = b.installedManagerPackage();
                if (provider == null) {
                    provider = VoiceRole.NONE;
                }
            }
            AppLogger.INSTANCE.info(TAG, "state=" + snap.getState() + " ver=" + snap.getVersion() + " uid=" + snap.getUid() + " provider=" + provider + " (" + reason + ")");
        }
    }
}
