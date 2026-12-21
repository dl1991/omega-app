package com.openminis.app.backup;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import androidx.autofill.HintConstants;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.cap.phone.shell.ShellService;
import com.openminis.app.R;
import com.openminis.app.backup.remote.LocalFolderDelivery;
import com.openminis.app.backup.remote.RcloneChunkedUpload;
import com.openminis.app.backup.remote.RcloneRemoteStore;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.service.BackupForegroundService;
import com.openminis.app.ui.chat.ToolTextTail;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.compress.compressors.bzip2.BZip2Constants;

/* JADX INFO: compiled from: BackupRunController.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0004QRSTB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010'\u001a\u00020(J\u0006\u0010)\u001a\u00020(J\u0006\u0010*\u001a\u00020(J\u0006\u0010+\u001a\u00020(J\u0006\u0010,\u001a\u00020(J\u0016\u0010-\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201J\u0016\u00102\u001a\u00020(2\u0006\u0010.\u001a\u00020/2\u0006\u00103\u001a\u000204J\u0018\u00105\u001a\u00020(2\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0002J \u0010:\u001a\u00020(2\u0006\u0010.\u001a\u00020/2\u0006\u0010;\u001a\u00020\u00052\u0006\u0010<\u001a\u00020\u0005H\u0002J9\u0010=\u001a\u00020(2\u0006\u0010.\u001a\u00020/2\u0006\u0010>\u001a\u00020?2\u0006\u00103\u001a\u0002042\u0012\u0010@\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020(0AH\u0000¢\u0006\u0002\bCJ\u001a\u0010D\u001a\u0004\u0018\u00010\u00052\u0006\u0010.\u001a\u00020/2\u0006\u0010E\u001a\u000204H\u0002JP\u0010F\u001a\b\u0012\u0004\u0012\u00020H0G2\u0006\u0010.\u001a\u00020/2\u0006\u0010I\u001a\u00020?2\u0006\u0010;\u001a\u00020\u00052\u000e\b\u0002\u0010J\u001a\b\u0012\u0004\u0012\u00020\u000b0K2\u0018\u0010L\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020(0MH\u0002J\u0015\u0010N\u001a\u00020\u00052\u0006\u0010O\u001a\u00020\"H\u0000¢\u0006\u0002\bPR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000eR\u0016\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0016\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0016\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\r¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000eR\u0016\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u000eR\u0016\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u000eR\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\r¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u000eR\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006U"}, d2 = {"Lcom/openminis/app/backup/BackupRunController;", "", "<init>", "()V", "TAG", "", "STOPPED_MARKER", "scope", "Lkotlinx/coroutines/CoroutineScope;", "_isRunning", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "isRunning", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "_statusText", "statusText", "getStatusText", "_errorText", "errorText", "getErrorText", "_exportReady", "Lcom/openminis/app/backup/BackupRunController$ExportResult;", "exportReady", "getExportReady", "_lastResult", "Lcom/openminis/app/backup/BackupRunController$RunResult;", "lastResult", "getLastResult", "_saveState", "Lcom/openminis/app/backup/BackupRunController$SaveState;", "saveState", "getSaveState", "_historyVersion", "", "historyVersion", "getHistoryVersion", "runJob", "Lkotlinx/coroutines/Job;", "clearError", "", "clearExportReady", "clearSaveState", "clearSettledSuccess", "stop", RootControl.KEY_START, "context", "Landroid/content/Context;", "request", "Lcom/openminis/app/backup/BackupRunController$Request;", "saveTo", "target", "Landroid/net/Uri;", "writeHistory", "history", "Lcom/openminis/app/backup/BackupHistory;", "record", "Lcom/openminis/app/backup/BackupHistory$Record;", "recordSavedToDevice", "backupId", HintConstants.AUTOFILL_HINT_NAME, "copyWithProgress", "source", "Ljava/io/File;", "onPercent", "Lkotlin/Function1;", "", "copyWithProgress$app_githubDebug", "displayName", "uri", "deliverToDestinations", "", "Lcom/openminis/app/backup/BackupHistory$DestinationOutcome;", "packageFile", "isCancelled", "Lkotlin/Function0;", "onProgress", "Lkotlin/Function2;", "humanBytesPlain", "bytes", "humanBytesPlain$app_githubDebug", "Request", "ExportResult", "RunResult", "SaveState", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BackupRunController {
    public static final String STOPPED_MARKER = "stopped";
    private static final String TAG = "BackupRunController";
    private static volatile Job runJob;
    public static final BackupRunController INSTANCE = new BackupRunController();
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));
    private static final MutableStateFlow<Boolean> _isRunning = StateFlowKt.MutableStateFlow(false);
    private static final StateFlow<Boolean> isRunning = FlowKt.asStateFlow(_isRunning);
    private static final MutableStateFlow<String> _statusText = StateFlowKt.MutableStateFlow(null);
    private static final StateFlow<String> statusText = FlowKt.asStateFlow(_statusText);
    private static final MutableStateFlow<String> _errorText = StateFlowKt.MutableStateFlow(null);
    private static final StateFlow<String> errorText = FlowKt.asStateFlow(_errorText);
    private static final MutableStateFlow<ExportResult> _exportReady = StateFlowKt.MutableStateFlow(null);
    private static final StateFlow<ExportResult> exportReady = FlowKt.asStateFlow(_exportReady);
    private static final MutableStateFlow<RunResult> _lastResult = StateFlowKt.MutableStateFlow(null);
    private static final StateFlow<RunResult> lastResult = FlowKt.asStateFlow(_lastResult);
    private static final MutableStateFlow<SaveState> _saveState = StateFlowKt.MutableStateFlow(null);
    private static final StateFlow<SaveState> saveState = FlowKt.asStateFlow(_saveState);
    private static final MutableStateFlow<Long> _historyVersion = StateFlowKt.MutableStateFlow(0L);
    private static final StateFlow<Long> historyVersion = FlowKt.asStateFlow(_historyVersion);
    public static final int $stable = 8;

    private BackupRunController() {
    }

    /* JADX INFO: compiled from: BackupRunController.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003J6\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/openminis/app/backup/BackupRunController$Request;", "", "categories", "", "Lcom/openminis/app/backup/BackupCategory;", "maxFileBytes", "", "passphrase", "", "<init>", "(Ljava/util/Set;Ljava/lang/Long;Ljava/lang/String;)V", "getCategories", "()Ljava/util/Set;", "getMaxFileBytes", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getPassphrase", "()Ljava/lang/String;", "encrypted", "", "getEncrypted", "()Z", "component1", "component2", "component3", "copy", "(Ljava/util/Set;Ljava/lang/Long;Ljava/lang/String;)Lcom/openminis/app/backup/BackupRunController$Request;", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Request {
        public static final int $stable = 8;
        private final Set<BackupCategory> categories;
        private final Long maxFileBytes;
        private final String passphrase;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Request copy$default(Request request, Set set, Long l, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                set = request.categories;
            }
            if ((i & 2) != 0) {
                l = request.maxFileBytes;
            }
            if ((i & 4) != 0) {
                str = request.passphrase;
            }
            return request.copy(set, l, str);
        }

        public final Set<BackupCategory> component1() {
            return this.categories;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Long getMaxFileBytes() {
            return this.maxFileBytes;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPassphrase() {
            return this.passphrase;
        }

        public final Request copy(Set<? extends BackupCategory> categories, Long maxFileBytes, String passphrase) {
            Intrinsics.checkNotNullParameter(categories, "categories");
            return new Request(categories, maxFileBytes, passphrase);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Request)) {
                return false;
            }
            Request request = (Request) other;
            return Intrinsics.areEqual(this.categories, request.categories) && Intrinsics.areEqual(this.maxFileBytes, request.maxFileBytes) && Intrinsics.areEqual(this.passphrase, request.passphrase);
        }

        public int hashCode() {
            return (((this.categories.hashCode() * 31) + (this.maxFileBytes == null ? 0 : this.maxFileBytes.hashCode())) * 31) + (this.passphrase != null ? this.passphrase.hashCode() : 0);
        }

        public String toString() {
            return "Request(categories=" + this.categories + ", maxFileBytes=" + this.maxFileBytes + ", passphrase=" + this.passphrase + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Request(Set<? extends BackupCategory> categories, Long maxFileBytes, String passphrase) {
            Intrinsics.checkNotNullParameter(categories, "categories");
            this.categories = categories;
            this.maxFileBytes = maxFileBytes;
            this.passphrase = passphrase;
        }

        public final Set<BackupCategory> getCategories() {
            return this.categories;
        }

        public final Long getMaxFileBytes() {
            return this.maxFileBytes;
        }

        public final String getPassphrase() {
            return this.passphrase;
        }

        public final boolean getEncrypted() {
            String str = this.passphrase;
            return !(str == null || str.length() == 0);
        }
    }

    /* JADX INFO: compiled from: BackupRunController.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\tHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/backup/BackupRunController$ExportResult;", "", "backupId", "", "packageFile", "Ljava/io/File;", "totalBytes", "", "skippedFiles", "", "<init>", "(Ljava/lang/String;Ljava/io/File;JI)V", "getBackupId", "()Ljava/lang/String;", "getPackageFile", "()Ljava/io/File;", "getTotalBytes", "()J", "getSkippedFiles", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ExportResult {
        public static final int $stable = 8;
        private final String backupId;
        private final File packageFile;
        private final int skippedFiles;
        private final long totalBytes;

        public static /* synthetic */ ExportResult copy$default(ExportResult exportResult, String str, File file, long j, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = exportResult.backupId;
            }
            if ((i2 & 2) != 0) {
                file = exportResult.packageFile;
            }
            File file2 = file;
            if ((i2 & 4) != 0) {
                j = exportResult.totalBytes;
            }
            long j2 = j;
            if ((i2 & 8) != 0) {
                i = exportResult.skippedFiles;
            }
            return exportResult.copy(str, file2, j2, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBackupId() {
            return this.backupId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final File getPackageFile() {
            return this.packageFile;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getTotalBytes() {
            return this.totalBytes;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getSkippedFiles() {
            return this.skippedFiles;
        }

        public final ExportResult copy(String backupId, File packageFile, long totalBytes, int skippedFiles) {
            Intrinsics.checkNotNullParameter(backupId, "backupId");
            Intrinsics.checkNotNullParameter(packageFile, "packageFile");
            return new ExportResult(backupId, packageFile, totalBytes, skippedFiles);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExportResult)) {
                return false;
            }
            ExportResult exportResult = (ExportResult) other;
            return Intrinsics.areEqual(this.backupId, exportResult.backupId) && Intrinsics.areEqual(this.packageFile, exportResult.packageFile) && this.totalBytes == exportResult.totalBytes && this.skippedFiles == exportResult.skippedFiles;
        }

        public int hashCode() {
            return (((((this.backupId.hashCode() * 31) + this.packageFile.hashCode()) * 31) + Long.hashCode(this.totalBytes)) * 31) + Integer.hashCode(this.skippedFiles);
        }

        public String toString() {
            return "ExportResult(backupId=" + this.backupId + ", packageFile=" + this.packageFile + ", totalBytes=" + this.totalBytes + ", skippedFiles=" + this.skippedFiles + ")";
        }

        public ExportResult(String backupId, File packageFile, long totalBytes, int skippedFiles) {
            Intrinsics.checkNotNullParameter(backupId, "backupId");
            Intrinsics.checkNotNullParameter(packageFile, "packageFile");
            this.backupId = backupId;
            this.packageFile = packageFile;
            this.totalBytes = totalBytes;
            this.skippedFiles = skippedFiles;
        }

        public final String getBackupId() {
            return this.backupId;
        }

        public final File getPackageFile() {
            return this.packageFile;
        }

        public final long getTotalBytes() {
            return this.totalBytes;
        }

        public final int getSkippedFiles() {
            return this.skippedFiles;
        }
    }

    /* JADX INFO: compiled from: BackupRunController.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\nHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\fHÆ\u0003JC\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010%\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0005HÖ\u0001J\t\u0010(\u001a\u00020\fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\u001b\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\u001d\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0016¨\u0006)"}, d2 = {"Lcom/openminis/app/backup/BackupRunController$RunResult;", "", "totalBytes", "", "skippedFiles", "", "destinations", "", "Lcom/openminis/app/backup/BackupHistory$DestinationOutcome;", "localCopyRemoved", "", "savedAs", "", "<init>", "(JILjava/util/List;ZLjava/lang/String;)V", "getTotalBytes", "()J", "getSkippedFiles", "()I", "getDestinations", "()Ljava/util/List;", "getLocalCopyRemoved", "()Z", "getSavedAs", "()Ljava/lang/String;", "allDelivered", "getAllDelivered", "localOnly", "getLocalOnly", "settled", "getSettled", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RunResult {
        public static final int $stable = 8;
        private final List<BackupHistory.DestinationOutcome> destinations;
        private final boolean localCopyRemoved;
        private final String savedAs;
        private final int skippedFiles;
        private final long totalBytes;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RunResult copy$default(RunResult runResult, long j, int i, List list, boolean z, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j = runResult.totalBytes;
            }
            long j2 = j;
            if ((i2 & 2) != 0) {
                i = runResult.skippedFiles;
            }
            int i3 = i;
            if ((i2 & 4) != 0) {
                list = runResult.destinations;
            }
            List list2 = list;
            if ((i2 & 8) != 0) {
                z = runResult.localCopyRemoved;
            }
            boolean z2 = z;
            if ((i2 & 16) != 0) {
                str = runResult.savedAs;
            }
            return runResult.copy(j2, i3, list2, z2, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getTotalBytes() {
            return this.totalBytes;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getSkippedFiles() {
            return this.skippedFiles;
        }

        public final List<BackupHistory.DestinationOutcome> component3() {
            return this.destinations;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getLocalCopyRemoved() {
            return this.localCopyRemoved;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getSavedAs() {
            return this.savedAs;
        }

        public final RunResult copy(long totalBytes, int skippedFiles, List<BackupHistory.DestinationOutcome> destinations, boolean localCopyRemoved, String savedAs) {
            Intrinsics.checkNotNullParameter(destinations, "destinations");
            return new RunResult(totalBytes, skippedFiles, destinations, localCopyRemoved, savedAs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RunResult)) {
                return false;
            }
            RunResult runResult = (RunResult) other;
            return this.totalBytes == runResult.totalBytes && this.skippedFiles == runResult.skippedFiles && Intrinsics.areEqual(this.destinations, runResult.destinations) && this.localCopyRemoved == runResult.localCopyRemoved && Intrinsics.areEqual(this.savedAs, runResult.savedAs);
        }

        public int hashCode() {
            return (((((((Long.hashCode(this.totalBytes) * 31) + Integer.hashCode(this.skippedFiles)) * 31) + this.destinations.hashCode()) * 31) + Boolean.hashCode(this.localCopyRemoved)) * 31) + (this.savedAs == null ? 0 : this.savedAs.hashCode());
        }

        public String toString() {
            return "RunResult(totalBytes=" + this.totalBytes + ", skippedFiles=" + this.skippedFiles + ", destinations=" + this.destinations + ", localCopyRemoved=" + this.localCopyRemoved + ", savedAs=" + this.savedAs + ")";
        }

        public RunResult(long totalBytes, int skippedFiles, List<BackupHistory.DestinationOutcome> destinations, boolean localCopyRemoved, String savedAs) {
            Intrinsics.checkNotNullParameter(destinations, "destinations");
            this.totalBytes = totalBytes;
            this.skippedFiles = skippedFiles;
            this.destinations = destinations;
            this.localCopyRemoved = localCopyRemoved;
            this.savedAs = savedAs;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ RunResult(long j, int i, List list, boolean z, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            boolean z2;
            String str2;
            if ((i2 & 8) == 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            if ((i2 & 16) == 0) {
                str2 = str;
            } else {
                str2 = null;
            }
            this(j, i, list, z2, str2);
        }

        public final long getTotalBytes() {
            return this.totalBytes;
        }

        public final int getSkippedFiles() {
            return this.skippedFiles;
        }

        public final List<BackupHistory.DestinationOutcome> getDestinations() {
            return this.destinations;
        }

        public final boolean getLocalCopyRemoved() {
            return this.localCopyRemoved;
        }

        public final String getSavedAs() {
            return this.savedAs;
        }

        public final boolean getAllDelivered() {
            boolean z;
            if (this.destinations.isEmpty()) {
                return false;
            }
            Iterable $this$all$iv = this.destinations;
            if (($this$all$iv instanceof Collection) && ((Collection) $this$all$iv).isEmpty()) {
                z = true;
            } else {
                for (Object element$iv : $this$all$iv) {
                    BackupHistory.DestinationOutcome it = (BackupHistory.DestinationOutcome) element$iv;
                    if (!it.getSucceeded()) {
                        z = false;
                    }
                }
                z = true;
            }
            return z;
        }

        public final boolean getLocalOnly() {
            return this.destinations.isEmpty();
        }

        public final boolean getSettled() {
            return getAllDelivered() || this.savedAs != null;
        }
    }

    /* JADX INFO: compiled from: BackupRunController.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/backup/BackupRunController$SaveState;", "", "Saving", "Saved", "Failed", "Lcom/openminis/app/backup/BackupRunController$SaveState$Failed;", "Lcom/openminis/app/backup/BackupRunController$SaveState$Saved;", "Lcom/openminis/app/backup/BackupRunController$SaveState$Saving;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface SaveState {

        /* JADX INFO: compiled from: BackupRunController.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/backup/BackupRunController$SaveState$Saving;", "Lcom/openminis/app/backup/BackupRunController$SaveState;", "percent", "", "<init>", "(I)V", "getPercent", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Saving implements SaveState {
            public static final int $stable = 0;
            private final int percent;

            public static /* synthetic */ Saving copy$default(Saving saving, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = saving.percent;
                }
                return saving.copy(i);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getPercent() {
                return this.percent;
            }

            public final Saving copy(int percent) {
                return new Saving(percent);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Saving) && this.percent == ((Saving) other).percent;
            }

            public int hashCode() {
                return Integer.hashCode(this.percent);
            }

            public String toString() {
                return "Saving(percent=" + this.percent + ")";
            }

            public Saving(int percent) {
                this.percent = percent;
            }

            public final int getPercent() {
                return this.percent;
            }
        }

        /* JADX INFO: compiled from: BackupRunController.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/backup/BackupRunController$SaveState$Saved;", "Lcom/openminis/app/backup/BackupRunController$SaveState;", HintConstants.AUTOFILL_HINT_NAME, "", "<init>", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Saved implements SaveState {
            public static final int $stable = 0;
            private final String name;

            public static /* synthetic */ Saved copy$default(Saved saved, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = saved.name;
                }
                return saved.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getName() {
                return this.name;
            }

            public final Saved copy(String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                return new Saved(name);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Saved) && Intrinsics.areEqual(this.name, ((Saved) other).name);
            }

            public int hashCode() {
                return this.name.hashCode();
            }

            public String toString() {
                return "Saved(name=" + this.name + ")";
            }

            public Saved(String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                this.name = name;
            }

            public final String getName() {
                return this.name;
            }
        }

        /* JADX INFO: compiled from: BackupRunController.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/backup/BackupRunController$SaveState$Failed;", "Lcom/openminis/app/backup/BackupRunController$SaveState;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Failed implements SaveState {
            public static final int $stable = 0;
            private final String message;

            public static /* synthetic */ Failed copy$default(Failed failed, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = failed.message;
                }
                return failed.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            public final Failed copy(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new Failed(message);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failed) && Intrinsics.areEqual(this.message, ((Failed) other).message);
            }

            public int hashCode() {
                return this.message.hashCode();
            }

            public String toString() {
                return "Failed(message=" + this.message + ")";
            }

            public Failed(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                this.message = message;
            }

            public final String getMessage() {
                return this.message;
            }
        }
    }

    public final StateFlow<Boolean> isRunning() {
        return isRunning;
    }

    public final StateFlow<String> getStatusText() {
        return statusText;
    }

    public final StateFlow<String> getErrorText() {
        return errorText;
    }

    public final StateFlow<ExportResult> getExportReady() {
        return exportReady;
    }

    public final StateFlow<RunResult> getLastResult() {
        return lastResult;
    }

    public final StateFlow<SaveState> getSaveState() {
        return saveState;
    }

    public final StateFlow<Long> getHistoryVersion() {
        return historyVersion;
    }

    public final void clearError() {
        _errorText.setValue(null);
    }

    public final void clearExportReady() {
        _exportReady.setValue(null);
    }

    public final void clearSaveState() {
        _saveState.setValue(null);
    }

    public final void clearSettledSuccess() {
        RunResult r;
        if (!_isRunning.getValue().booleanValue() && (r = _lastResult.getValue()) != null && r.getSettled()) {
            _lastResult.setValue(null);
        }
    }

    public final void stop() {
        Job job = runJob;
        if (job == null) {
            return;
        }
        AppLogger.INSTANCE.info(TAG, "[Backup] user requested stop");
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11, types: [T, com.openminis.app.backup.BackupHistory$Record] */
    public final boolean start(Context context, Request request) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        if (_isRunning.getValue().booleanValue()) {
            return false;
        }
        Context app = context.getApplicationContext();
        Set<BackupCategory> categories = request.getCategories();
        _isRunning.setValue(true);
        _errorText.setValue(null);
        _lastResult.setValue(null);
        _exportReady.setValue(null);
        _saveState.setValue(null);
        _statusText.setValue("Starting…");
        BackupHistory.Companion companion = BackupHistory.INSTANCE;
        Intrinsics.checkNotNull(app);
        final BackupHistory history = companion.get(app);
        final List log = new ArrayList();
        final Ref.ObjectRef record = new Ref.ObjectRef();
        long jCurrentTimeMillis = System.currentTimeMillis();
        BackupHistory.Status status = BackupHistory.Status.RUNNING;
        Set<BackupCategory> $this$map$iv = categories;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            BackupCategory it = (BackupCategory) item$iv$iv;
            destination$iv$iv.add(it.getKey());
        }
        record.element = new BackupHistory.Record((String) null, "", jCurrentTimeMillis, (Long) null, status, CollectionsKt.sorted((List) destination$iv$iv), request.getEncrypted(), 0L, 0, (List) null, (String) null, (List) null, (List) null, (String) null, 16265, (DefaultConstructorMarker) null);
        writeHistory(history, (BackupHistory.Record) record.element);
        ThrottledWriter historyWriter = new ThrottledWriter(0L, null, new Function2() { // from class: com.openminis.app.backup.BackupRunController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return BackupRunController.start$lambda$3(((Long) obj).longValue(), (Function0) obj2);
            }
        }, new Function0() { // from class: com.openminis.app.backup.BackupRunController$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BackupRunController.start$lambda$4(history, record, log);
            }
        }, 3, null);
        runJob = BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C14351(app, record, historyWriter, categories, request, log, null), 3, null);
        BackupForegroundService.INSTANCE.start(app);
        return true;
    }

    static /* synthetic */ void start$note$default(List list, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        start$note(list, str, z, z2);
    }

    private static final void start$note(List<BackupHistory.LogEntry> list, String line, boolean problem, boolean z) {
        BackupHistory.LogEntry entry = new BackupHistory.LogEntry(System.currentTimeMillis(), line, problem, z);
        synchronized (list) {
            BackupLogRules.INSTANCE.append(list, entry);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<BackupHistory.LogEntry> start$logSnapshot(List<BackupHistory.LogEntry> list) {
        List<BackupHistory.LogEntry> list2;
        synchronized (list) {
            list2 = CollectionsKt.toList(list);
        }
        return list2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit start$lambda$3(long delayMs, Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new BackupRunController$start$historyWriter$1$1(delayMs, block, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit start$lambda$4(BackupHistory $history, Ref.ObjectRef $record, List $log) {
        INSTANCE.writeHistory($history, BackupHistory.Record.copy$default((BackupHistory.Record) $record.element, null, null, 0L, null, null, null, false, 0L, 0, null, null, null, start$logSnapshot($log), null, 12287, null));
        return Unit.INSTANCE;
    }

    static /* synthetic */ void start$progress$default(ThrottledWriter throttledWriter, List list, String str, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        start$progress(throttledWriter, list, str, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$progress(ThrottledWriter historyWriter, List<BackupHistory.LogEntry> list, String line, boolean z) {
        _statusText.setValue(line);
        start$note$default(list, line, false, z, 4, null);
        historyWriter.request();
    }

    /* JADX INFO: renamed from: com.openminis.app.backup.BackupRunController$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BackupRunController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.backup.BackupRunController$start$1", f = "BackupRunController.kt", i = {1, 2, 2, 2, 2}, l = {215, 231, BZip2Constants.MAX_ALPHA_SIZE}, m = "invokeSuspend", n = {ShellService.KEY_COPY_SUMMARY, ShellService.KEY_COPY_SUMMARY, "outcomes", "localRemoved", "freed"}, s = {"L$0", "L$0", "L$1", "I$0", "J$0"})
    static final class C14351 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $app;
        final /* synthetic */ Set<BackupCategory> $cats;
        final /* synthetic */ ThrottledWriter $historyWriter;
        final /* synthetic */ List<BackupHistory.LogEntry> $log;
        final /* synthetic */ Ref.ObjectRef<BackupHistory.Record> $record;
        final /* synthetic */ Request $request;
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C14351(Context context, Ref.ObjectRef<BackupHistory.Record> objectRef, ThrottledWriter throttledWriter, Set<? extends BackupCategory> set, Request request, List<BackupHistory.LogEntry> list, Continuation<? super C14351> continuation) {
            super(2, continuation);
            this.$app = context;
            this.$record = objectRef;
            this.$historyWriter = throttledWriter;
            this.$cats = set;
            this.$request = request;
            this.$log = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14351(this.$app, this.$record, this.$historyWriter, this.$cats, this.$request, this.$log, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14351) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:117:0x03ec  */
        /* JADX WARN: Code duplicated, block: B:120:0x03f8  */
        /* JADX WARN: Code duplicated, block: B:121:0x03fa  */
        /* JADX WARN: Code duplicated, block: B:137:0x02ae A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:139:0x029a A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:145:0x0176 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:146:0x0174 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:147:? A[LOOP:3: B:56:0x0160->B:147:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:31:0x00b9 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:32:0x00ba  */
        /* JADX WARN: Code duplicated, block: B:36:0x00ce A[Catch: all -> 0x03ad, Exception -> 0x03b5, CancellationException -> 0x03bc, TRY_LEAVE, TryCatch #9 {CancellationException -> 0x03bc, Exception -> 0x03b5, all -> 0x03ad, blocks: (B:33:0x00bb, B:34:0x00c8, B:36:0x00ce, B:40:0x00fa), top: B:130:0x00bb }] */
        /* JADX WARN: Code duplicated, block: B:38:0x00de A[Catch: all -> 0x004d, Exception -> 0x0052, CancellationException -> 0x0057, TRY_ENTER, TRY_LEAVE, TryCatch #7 {CancellationException -> 0x0057, Exception -> 0x0052, all -> 0x004d, blocks: (B:67:0x01a9, B:69:0x01b1, B:16:0x003f, B:38:0x00de, B:17:0x0046, B:29:0x008b, B:26:0x0062), top: B:129:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:40:0x00fa A[Catch: all -> 0x03ad, Exception -> 0x03b5, CancellationException -> 0x03bc, TRY_ENTER, TRY_LEAVE, TryCatch #9 {CancellationException -> 0x03bc, Exception -> 0x03b5, all -> 0x03ad, blocks: (B:33:0x00bb, B:34:0x00c8, B:36:0x00ce, B:40:0x00fa), top: B:130:0x00bb }] */
        /* JADX WARN: Code duplicated, block: B:45:0x0129  */
        /* JADX WARN: Code duplicated, block: B:46:0x012c  */
        /* JADX WARN: Code duplicated, block: B:50:0x0149 A[Catch: all -> 0x039c, Exception -> 0x03a2, CancellationException -> 0x03a7, TryCatch #8 {CancellationException -> 0x03a7, Exception -> 0x03a2, all -> 0x039c, blocks: (B:43:0x0123, B:47:0x012e, B:42:0x0109, B:48:0x013d, B:50:0x0149, B:52:0x0151, B:63:0x0179, B:55:0x015c, B:56:0x0160, B:58:0x0166, B:72:0x01fe, B:74:0x0207, B:75:0x0224), top: B:132:0x0123 }] */
        /* JADX WARN: Code duplicated, block: B:52:0x0151 A[Catch: all -> 0x039c, Exception -> 0x03a2, CancellationException -> 0x03a7, TryCatch #8 {CancellationException -> 0x03a7, Exception -> 0x03a2, all -> 0x039c, blocks: (B:43:0x0123, B:47:0x012e, B:42:0x0109, B:48:0x013d, B:50:0x0149, B:52:0x0151, B:63:0x0179, B:55:0x015c, B:56:0x0160, B:58:0x0166, B:72:0x01fe, B:74:0x0207, B:75:0x0224), top: B:132:0x0123 }] */
        /* JADX WARN: Code duplicated, block: B:55:0x015c A[Catch: all -> 0x039c, Exception -> 0x03a2, CancellationException -> 0x03a7, TryCatch #8 {CancellationException -> 0x03a7, Exception -> 0x03a2, all -> 0x039c, blocks: (B:43:0x0123, B:47:0x012e, B:42:0x0109, B:48:0x013d, B:50:0x0149, B:52:0x0151, B:63:0x0179, B:55:0x015c, B:56:0x0160, B:58:0x0166, B:72:0x01fe, B:74:0x0207, B:75:0x0224), top: B:132:0x0123 }] */
        /* JADX WARN: Code duplicated, block: B:58:0x0166 A[Catch: all -> 0x039c, Exception -> 0x03a2, CancellationException -> 0x03a7, TryCatch #8 {CancellationException -> 0x03a7, Exception -> 0x03a2, all -> 0x039c, blocks: (B:43:0x0123, B:47:0x012e, B:42:0x0109, B:48:0x013d, B:50:0x0149, B:52:0x0151, B:63:0x0179, B:55:0x015c, B:56:0x0160, B:58:0x0166, B:72:0x01fe, B:74:0x0207, B:75:0x0224), top: B:132:0x0123 }] */
        /* JADX WARN: Code duplicated, block: B:63:0x0179 A[Catch: all -> 0x039c, Exception -> 0x03a2, CancellationException -> 0x03a7, TRY_LEAVE, TryCatch #8 {CancellationException -> 0x03a7, Exception -> 0x03a2, all -> 0x039c, blocks: (B:43:0x0123, B:47:0x012e, B:42:0x0109, B:48:0x013d, B:50:0x0149, B:52:0x0151, B:63:0x0179, B:55:0x015c, B:56:0x0160, B:58:0x0166, B:72:0x01fe, B:74:0x0207, B:75:0x0224), top: B:132:0x0123 }] */
        /* JADX WARN: Code duplicated, block: B:65:0x01a4 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:66:0x01a5  */
        /* JADX WARN: Code duplicated, block: B:69:0x01b1 A[Catch: all -> 0x004d, Exception -> 0x0052, CancellationException -> 0x0057, TRY_LEAVE, TryCatch #7 {CancellationException -> 0x0057, Exception -> 0x0052, all -> 0x004d, blocks: (B:67:0x01a9, B:69:0x01b1, B:16:0x003f, B:38:0x00de, B:17:0x0046, B:29:0x008b, B:26:0x0062), top: B:129:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:71:0x01f9  */
        /* JADX WARN: Code duplicated, block: B:74:0x0207 A[Catch: all -> 0x039c, Exception -> 0x03a2, CancellationException -> 0x03a7, TryCatch #8 {CancellationException -> 0x03a7, Exception -> 0x03a2, all -> 0x039c, blocks: (B:43:0x0123, B:47:0x012e, B:42:0x0109, B:48:0x013d, B:50:0x0149, B:52:0x0151, B:63:0x0179, B:55:0x015c, B:56:0x0160, B:58:0x0166, B:72:0x01fe, B:74:0x0207, B:75:0x0224), top: B:132:0x0123 }] */
        /* JADX WARN: Code duplicated, block: B:75:0x0224 A[Catch: all -> 0x039c, Exception -> 0x03a2, CancellationException -> 0x03a7, TRY_LEAVE, TryCatch #8 {CancellationException -> 0x03a7, Exception -> 0x03a2, all -> 0x039c, blocks: (B:43:0x0123, B:47:0x012e, B:42:0x0109, B:48:0x013d, B:50:0x0149, B:52:0x0151, B:63:0x0179, B:55:0x015c, B:56:0x0160, B:58:0x0166, B:72:0x01fe, B:74:0x0207, B:75:0x0224), top: B:132:0x0123 }] */
        /* JADX WARN: Code duplicated, block: B:79:0x0272  */
        /* JADX WARN: Code duplicated, block: B:80:0x0274  */
        /* JADX WARN: Code duplicated, block: B:84:0x02a0 A[Catch: all -> 0x002d, Exception -> 0x0031, CancellationException -> 0x0035, TryCatch #7 {all -> 0x002d, blocks: (B:7:0x0026, B:77:0x0244, B:81:0x0275, B:82:0x029a, B:84:0x02a0, B:86:0x02ae, B:87:0x02b2, B:89:0x02c1, B:90:0x02fa, B:92:0x0317, B:94:0x031d, B:96:0x0326, B:97:0x0348, B:99:0x034e, B:100:0x036f, B:95:0x0322, B:114:0x03c4, B:118:0x03ed, B:122:0x03fb, B:125:0x0466, B:126:0x04b8), top: B:129:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:89:0x02c1 A[Catch: all -> 0x002d, Exception -> 0x0031, CancellationException -> 0x0035, TryCatch #7 {all -> 0x002d, blocks: (B:7:0x0026, B:77:0x0244, B:81:0x0275, B:82:0x029a, B:84:0x02a0, B:86:0x02ae, B:87:0x02b2, B:89:0x02c1, B:90:0x02fa, B:92:0x0317, B:94:0x031d, B:96:0x0326, B:97:0x0348, B:99:0x034e, B:100:0x036f, B:95:0x0322, B:114:0x03c4, B:118:0x03ed, B:122:0x03fb, B:125:0x0466, B:126:0x04b8), top: B:129:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:92:0x0317 A[Catch: all -> 0x002d, Exception -> 0x0031, CancellationException -> 0x0035, TryCatch #7 {all -> 0x002d, blocks: (B:7:0x0026, B:77:0x0244, B:81:0x0275, B:82:0x029a, B:84:0x02a0, B:86:0x02ae, B:87:0x02b2, B:89:0x02c1, B:90:0x02fa, B:92:0x0317, B:94:0x031d, B:96:0x0326, B:97:0x0348, B:99:0x034e, B:100:0x036f, B:95:0x0322, B:114:0x03c4, B:118:0x03ed, B:122:0x03fb, B:125:0x0466, B:126:0x04b8), top: B:129:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:95:0x0322 A[Catch: all -> 0x002d, Exception -> 0x0031, CancellationException -> 0x0035, TryCatch #7 {all -> 0x002d, blocks: (B:7:0x0026, B:77:0x0244, B:81:0x0275, B:82:0x029a, B:84:0x02a0, B:86:0x02ae, B:87:0x02b2, B:89:0x02c1, B:90:0x02fa, B:92:0x0317, B:94:0x031d, B:96:0x0326, B:97:0x0348, B:99:0x034e, B:100:0x036f, B:95:0x0322, B:114:0x03c4, B:118:0x03ed, B:122:0x03fb, B:125:0x0466, B:126:0x04b8), top: B:129:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:99:0x034e A[Catch: all -> 0x002d, Exception -> 0x0031, CancellationException -> 0x0035, LOOP:1: B:97:0x0348->B:99:0x034e, LOOP_END, TryCatch #7 {all -> 0x002d, blocks: (B:7:0x0026, B:77:0x0244, B:81:0x0275, B:82:0x029a, B:84:0x02a0, B:86:0x02ae, B:87:0x02b2, B:89:0x02c1, B:90:0x02fa, B:92:0x0317, B:94:0x031d, B:96:0x0326, B:97:0x0348, B:99:0x034e, B:100:0x036f, B:95:0x0322, B:114:0x03c4, B:118:0x03ed, B:122:0x03fb, B:125:0x0466, B:126:0x04b8), top: B:129:0x000d }] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v1 */
        /* JADX WARN: Type inference failed for: r2v2 */
        /* JADX WARN: Type inference failed for: r2v20 */
        /* JADX WARN: Type inference failed for: r2v3 */
        /* JADX WARN: Type inference failed for: r39v0 */
        /* JADX WARN: Type inference failed for: r3v0, types: [int] */
        /* JADX WARN: Type inference failed for: r3v1 */
        /* JADX WARN: Type inference failed for: r3v28 */
        /* JADX WARN: Type inference failed for: r3v3 */
        /* JADX WARN: Type inference failed for: r3v5 */
        /* JADX WARN: Type inference failed for: r3v57, types: [T, com.openminis.app.backup.BackupHistory$Record] */
        /* JADX WARN: Type inference failed for: r3v61 */
        /* JADX WARN: Type inference failed for: r3v65 */
        /* JADX WARN: Type inference failed for: r5v14, types: [T, com.openminis.app.backup.BackupHistory$Record] */
        /* JADX WARN: Type inference failed for: r5v9, types: [T, com.openminis.app.backup.BackupHistory$Record] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CancellationException e;
            Exception e2;
            CancellationException e3;
            String message;
            String message2;
            String str;
            Object $result;
            Object objWithContext;
            BackupExporter.Summary summary;
            Object objWithContext2;
            BackupExporter.Summary summary2;
            List outcomes;
            List<BackupHistory.LogEntry> list;
            Object $result2;
            int i;
            List outcomes2;
            BackupExporter.Summary summary3;
            List $this$all$iv;
            Iterator it;
            boolean z;
            Object element$iv;
            long freed;
            Object objWithContext3;
            Object $result3;
            int i2;
            BackupHistory.DestinationOutcome it2;
            String str2;
            boolean z2;
            boolean z3;
            Collection destination$iv$iv;
            List failed;
            BackupHistory.Status status;
            Collection destination$iv$iv2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r3 = this.label;
            try {
                try {
                    switch (r3) {
                        case 0:
                            ResultKt.throwOnFailure(obj);
                            $result = obj;
                            this.label = 1;
                            objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new BackupRunController$start$1$summary$1(this.$app, this.$cats, this.$request, this.$historyWriter, this.$log, null), this);
                            if (objWithContext == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            summary = (BackupExporter.Summary) objWithContext;
                            this.L$0 = summary;
                            this.label = 2;
                            objWithContext2 = BuildersKt.withContext(Dispatchers.getIO(), new BackupRunController$start$1$outcomes$1(this.$app, summary, this.$historyWriter, this.$log, null), this);
                            if (objWithContext2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            summary2 = summary;
                            try {
                                outcomes = (List) objWithContext2;
                                List $this$forEach$iv = outcomes;
                                list = this.$log;
                                for (Object element$iv2 : $this$forEach$iv) {
                                    it2 = (BackupHistory.DestinationOutcome) element$iv2;
                                    if (it2.getSucceeded()) {
                                        str2 = "Delivered to " + it2.getName();
                                    } else {
                                        str2 = "Delivery to " + it2.getName() + " failed: " + it2.getDetail();
                                    }
                                    try {
                                        if (it2.getSucceeded()) {
                                            z2 = false;
                                        } else {
                                            z2 = true;
                                        }
                                        BackupRunController.start$note$default(list, str2, z2, false, 8, null);
                                        $result = $result;
                                    } catch (CancellationException e4) {
                                        e3 = e4;
                                        AppLogger.INSTANCE.info(BackupRunController.TAG, "[Backup] export cancelled by user");
                                        BackupRunController.start$note$default(this.$log, "stopped", true, false, 8, null);
                                        this.$record.element = BackupHistory.Record.copy$default(this.$record.element, null, null, 0L, Boxing.boxLong(System.currentTimeMillis()), BackupHistory.Status.FAILED, null, false, 0L, 0, null, null, null, BackupRunController.start$logSnapshot(this.$log), "stopped", 4071, null);
                                        throw e3;
                                    } catch (Exception e5) {
                                        e2 = e5;
                                        AppLogger.INSTANCE.error(BackupRunController.TAG, "[Backup] export failed: " + e2.getMessage());
                                        MutableStateFlow mutableStateFlow = BackupRunController._errorText;
                                        message = e2.getMessage();
                                        if (message == null) {
                                            message = "Backup failed.";
                                        }
                                        mutableStateFlow.setValue(message);
                                        List<BackupHistory.LogEntry> list2 = this.$log;
                                        message2 = e2.getMessage();
                                        if (message2 == null) {
                                            str = "Backup failed.";
                                        } else {
                                            str = message2;
                                        }
                                        BackupRunController.start$note$default(list2, str, true, false, 8, null);
                                        Ref.ObjectRef<BackupHistory.Record> objectRef = this.$record;
                                        BackupHistory.Record record = this.$record.element;
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        objectRef.element = BackupHistory.Record.copy$default(record, null, null, 0L, Boxing.boxLong(jCurrentTimeMillis), BackupHistory.Status.FAILED, null, false, 0L, 0, null, null, null, BackupRunController.start$logSnapshot(this.$log), e2.getMessage(), 4071, null);
                                        BackupRunController backupRunController = BackupRunController.INSTANCE;
                                        BackupRunController.runJob = null;
                                        BackupRunController._statusText.setValue(null);
                                        this.$historyWriter.close();
                                        BackupRunController._isRunning.setValue(Boxing.boxBoolean(false));
                                        return Unit.INSTANCE;
                                    } catch (Throwable th) {
                                        e = th;
                                        BackupRunController backupRunController2 = BackupRunController.INSTANCE;
                                        BackupRunController.runJob = null;
                                        BackupRunController._statusText.setValue(null);
                                        this.$historyWriter.close();
                                        BackupRunController._isRunning.setValue(Boxing.boxBoolean(false));
                                        throw e;
                                    }
                                }
                                $result2 = $result;
                                i = 0;
                                if (!outcomes.isEmpty()) {
                                    $this$all$iv = outcomes;
                                    if (($this$all$iv instanceof Collection) || !$this$all$iv.isEmpty()) {
                                        it = $this$all$iv.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                element$iv = it.next();
                                                if (!((BackupHistory.DestinationOutcome) element$iv).getSucceeded()) {
                                                    z = false;
                                                }
                                            } else {
                                                z = true;
                                            }
                                        }
                                    } else {
                                        z = true;
                                    }
                                    if (z) {
                                        freed = summary2.getPackageFile().length();
                                        this.L$0 = summary2;
                                        this.L$1 = outcomes;
                                        this.I$0 = 0;
                                        this.J$0 = freed;
                                        this.label = 3;
                                        objWithContext3 = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass3(summary2, null), this);
                                        if (objWithContext3 == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        $result3 = objWithContext3;
                                        i2 = 0;
                                        r3 = $result2;
                                        if (((Boolean) $result3).booleanValue()) {
                                            String msg = this.$app.getString(R.string.backup_local_removed, BackupRunController.INSTANCE.humanBytesPlain$app_githubDebug(freed));
                                            Intrinsics.checkNotNullExpressionValue(msg, "getString(...)");
                                            AppLogger.INSTANCE.info(BackupRunController.TAG, "[Backup] " + msg);
                                            BackupRunController.start$note$default(this.$log, msg, false, false, 12, null);
                                            outcomes2 = outcomes;
                                            summary3 = summary2;
                                            i = 1;
                                        } else {
                                            i = i2;
                                            outcomes2 = outcomes;
                                            summary3 = summary2;
                                        }
                                    }
                                    BackupRunController._exportReady.setValue(new ExportResult(summary3.getBackupId(), summary3.getPackageFile(), summary3.getTotalBytes(), summary3.getSkippedFiles()));
                                    MutableStateFlow mutableStateFlow2 = BackupRunController._lastResult;
                                    long totalBytes = summary3.getTotalBytes();
                                    int skippedFiles = summary3.getSkippedFiles();
                                    if (i != 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    mutableStateFlow2.setValue(new RunResult(totalBytes, skippedFiles, outcomes2, z3, null, 16, null));
                                    Iterable $this$filterNotTo$iv$iv = outcomes2;
                                    destination$iv$iv = new ArrayList();
                                    for (Object element$iv$iv : $this$filterNotTo$iv$iv) {
                                        if (!((BackupHistory.DestinationOutcome) element$iv$iv).getSucceeded()) {
                                            destination$iv$iv.add(element$iv$iv);
                                        }
                                    }
                                    failed = (List) destination$iv$iv;
                                    if (!failed.isEmpty()) {
                                        BackupRunController._errorText.setValue("Saved locally, but delivery failed for: " + CollectionsKt.joinToString$default(failed, ReadableCore.clauseSeparatorKey, null, null, 0, null, new Function1() { // from class: com.openminis.app.backup.BackupRunController$start$1$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj2) {
                                                return BackupRunController.C14351.invokeSuspend$lambda$3((BackupHistory.DestinationOutcome) obj2);
                                            }
                                        }, 30, null));
                                    }
                                    Ref.ObjectRef<BackupHistory.Record> objectRef2 = this.$record;
                                    BackupHistory.Record record2 = this.$record.element;
                                    String backupId = summary3.getBackupId();
                                    Long lBoxLong = Boxing.boxLong(System.currentTimeMillis());
                                    if (failed.isEmpty() || summary3.getSkippedFiles() != 0) {
                                        status = BackupHistory.Status.COMPLETED_WITH_ISSUES;
                                    } else {
                                        status = BackupHistory.Status.SUCCEEDED;
                                    }
                                    long totalBytes2 = summary3.getTotalBytes();
                                    int skippedFiles2 = summary3.getSkippedFiles();
                                    Iterable $this$map$iv = summary3.getSkippedPaths();
                                    destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                                    for (Object item$iv$iv : $this$map$iv) {
                                        BackupBlobStore.SkippedPath it3 = (BackupBlobStore.SkippedPath) item$iv$iv;
                                        destination$iv$iv2.add(new BackupHistory.SkippedEntry(it3.getPath(), it3.getSize(), (String) null, 4, (DefaultConstructorMarker) null));
                                    }
                                    objectRef2.element = BackupHistory.Record.copy$default(record2, null, backupId, 0L, lBoxLong, status, null, false, totalBytes2, skippedFiles2, (List) destination$iv$iv2, summary3.getPackageFile().getName(), outcomes2, BackupRunController.start$logSnapshot(this.$log), null, 8293, null);
                                    BackupRunController backupRunController3 = BackupRunController.INSTANCE;
                                    BackupRunController.runJob = null;
                                    BackupRunController._statusText.setValue(null);
                                    this.$historyWriter.close();
                                    BackupRunController._isRunning.setValue(Boxing.boxBoolean(false));
                                    return Unit.INSTANCE;
                                }
                                if (outcomes.isEmpty()) {
                                    List<BackupHistory.LogEntry> list3 = this.$log;
                                    String string = this.$app.getString(R.string.backup_result_local_pending);
                                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                    BackupRunController.start$note$default(list3, string, false, false, 12, null);
                                } else {
                                    List<BackupHistory.LogEntry> list4 = this.$log;
                                    String string2 = this.$app.getString(R.string.backup_local_kept);
                                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                    BackupRunController.start$note$default(list4, string2, false, false, 12, null);
                                }
                                outcomes2 = outcomes;
                                summary3 = summary2;
                                BackupRunController._exportReady.setValue(new ExportResult(summary3.getBackupId(), summary3.getPackageFile(), summary3.getTotalBytes(), summary3.getSkippedFiles()));
                                MutableStateFlow mutableStateFlow3 = BackupRunController._lastResult;
                                long totalBytes3 = summary3.getTotalBytes();
                                int skippedFiles3 = summary3.getSkippedFiles();
                                if (i != 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                mutableStateFlow3.setValue(new RunResult(totalBytes3, skippedFiles3, outcomes2, z3, null, 16, null));
                                Iterable $this$filterNotTo$iv$iv2 = outcomes2;
                                destination$iv$iv = new ArrayList();
                                while (r9.hasNext()) {
                                    if (!((BackupHistory.DestinationOutcome) element$iv$iv).getSucceeded()) {
                                        destination$iv$iv.add(element$iv$iv);
                                    }
                                }
                                failed = (List) destination$iv$iv;
                                if (!failed.isEmpty()) {
                                    BackupRunController._errorText.setValue("Saved locally, but delivery failed for: " + CollectionsKt.joinToString$default(failed, ReadableCore.clauseSeparatorKey, null, null, 0, null, new Function1() { // from class: com.openminis.app.backup.BackupRunController$start$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return BackupRunController.C14351.invokeSuspend$lambda$3((BackupHistory.DestinationOutcome) obj2);
                                        }
                                    }, 30, null));
                                }
                                Ref.ObjectRef<BackupHistory.Record> objectRef3 = this.$record;
                                BackupHistory.Record record3 = this.$record.element;
                                String backupId2 = summary3.getBackupId();
                                Long lBoxLong2 = Boxing.boxLong(System.currentTimeMillis());
                                if (failed.isEmpty()) {
                                    status = BackupHistory.Status.COMPLETED_WITH_ISSUES;
                                } else {
                                    status = BackupHistory.Status.COMPLETED_WITH_ISSUES;
                                }
                                long totalBytes4 = summary3.getTotalBytes();
                                int skippedFiles4 = summary3.getSkippedFiles();
                                Iterable $this$map$iv2 = summary3.getSkippedPaths();
                                destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                                while (r10.hasNext()) {
                                    BackupBlobStore.SkippedPath it4 = (BackupBlobStore.SkippedPath) item$iv$iv;
                                    destination$iv$iv2.add(new BackupHistory.SkippedEntry(it4.getPath(), it4.getSize(), (String) null, 4, (DefaultConstructorMarker) null));
                                }
                                objectRef3.element = BackupHistory.Record.copy$default(record3, null, backupId2, 0L, lBoxLong2, status, null, false, totalBytes4, skippedFiles4, (List) destination$iv$iv2, summary3.getPackageFile().getName(), outcomes2, BackupRunController.start$logSnapshot(this.$log), null, 8293, null);
                                break;
                            } catch (CancellationException e6) {
                                e3 = e6;
                            } catch (Exception e7) {
                                e2 = e7;
                            } catch (Throwable th2) {
                                e = th2;
                            }
                            BackupRunController backupRunController4 = BackupRunController.INSTANCE;
                            BackupRunController.runJob = null;
                            BackupRunController._statusText.setValue(null);
                            this.$historyWriter.close();
                            BackupRunController._isRunning.setValue(Boxing.boxBoolean(false));
                            return Unit.INSTANCE;
                        case 1:
                            $result = obj;
                            ResultKt.throwOnFailure($result);
                            objWithContext = $result;
                            summary = (BackupExporter.Summary) objWithContext;
                            this.L$0 = summary;
                            this.label = 2;
                            objWithContext2 = BuildersKt.withContext(Dispatchers.getIO(), new BackupRunController$start$1$outcomes$1(this.$app, summary, this.$historyWriter, this.$log, null), this);
                            if (objWithContext2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            summary2 = summary;
                            outcomes = (List) objWithContext2;
                            List $this$forEach$iv2 = outcomes;
                            list = this.$log;
                            while (r13.hasNext()) {
                                it2 = (BackupHistory.DestinationOutcome) element$iv2;
                                if (it2.getSucceeded()) {
                                    str2 = "Delivered to " + it2.getName();
                                } else {
                                    str2 = "Delivery to " + it2.getName() + " failed: " + it2.getDetail();
                                }
                                if (it2.getSucceeded()) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                BackupRunController.start$note$default(list, str2, z2, false, 8, null);
                                $result = $result;
                            }
                            $result2 = $result;
                            i = 0;
                            if (!outcomes.isEmpty()) {
                                $this$all$iv = outcomes;
                                if ($this$all$iv instanceof Collection) {
                                    it = $this$all$iv.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            element$iv = it.next();
                                            if (!((BackupHistory.DestinationOutcome) element$iv).getSucceeded()) {
                                                z = false;
                                            }
                                        } else {
                                            z = true;
                                        }
                                    }
                                } else {
                                    it = $this$all$iv.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            element$iv = it.next();
                                            if (!((BackupHistory.DestinationOutcome) element$iv).getSucceeded()) {
                                                z = false;
                                            }
                                        } else {
                                            z = true;
                                        }
                                    }
                                }
                                if (z) {
                                    freed = summary2.getPackageFile().length();
                                    this.L$0 = summary2;
                                    this.L$1 = outcomes;
                                    this.I$0 = 0;
                                    this.J$0 = freed;
                                    this.label = 3;
                                    objWithContext3 = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass3(summary2, null), this);
                                    if (objWithContext3 == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    $result3 = objWithContext3;
                                    i2 = 0;
                                    r3 = $result2;
                                    if (((Boolean) $result3).booleanValue()) {
                                        String msg2 = this.$app.getString(R.string.backup_local_removed, BackupRunController.INSTANCE.humanBytesPlain$app_githubDebug(freed));
                                        Intrinsics.checkNotNullExpressionValue(msg2, "getString(...)");
                                        AppLogger.INSTANCE.info(BackupRunController.TAG, "[Backup] " + msg2);
                                        BackupRunController.start$note$default(this.$log, msg2, false, false, 12, null);
                                        outcomes2 = outcomes;
                                        summary3 = summary2;
                                        i = 1;
                                    } else {
                                        i = i2;
                                        outcomes2 = outcomes;
                                        summary3 = summary2;
                                    }
                                }
                                BackupRunController._exportReady.setValue(new ExportResult(summary3.getBackupId(), summary3.getPackageFile(), summary3.getTotalBytes(), summary3.getSkippedFiles()));
                                MutableStateFlow mutableStateFlow4 = BackupRunController._lastResult;
                                long totalBytes5 = summary3.getTotalBytes();
                                int skippedFiles5 = summary3.getSkippedFiles();
                                if (i != 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                mutableStateFlow4.setValue(new RunResult(totalBytes5, skippedFiles5, outcomes2, z3, null, 16, null));
                                Iterable $this$filterNotTo$iv$iv3 = outcomes2;
                                destination$iv$iv = new ArrayList();
                                while (r9.hasNext()) {
                                    if (!((BackupHistory.DestinationOutcome) element$iv$iv).getSucceeded()) {
                                        destination$iv$iv.add(element$iv$iv);
                                    }
                                }
                                failed = (List) destination$iv$iv;
                                if (!failed.isEmpty()) {
                                    BackupRunController._errorText.setValue("Saved locally, but delivery failed for: " + CollectionsKt.joinToString$default(failed, ReadableCore.clauseSeparatorKey, null, null, 0, null, new Function1() { // from class: com.openminis.app.backup.BackupRunController$start$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return BackupRunController.C14351.invokeSuspend$lambda$3((BackupHistory.DestinationOutcome) obj2);
                                        }
                                    }, 30, null));
                                }
                                Ref.ObjectRef<BackupHistory.Record> objectRef4 = this.$record;
                                BackupHistory.Record record4 = this.$record.element;
                                String backupId3 = summary3.getBackupId();
                                Long lBoxLong3 = Boxing.boxLong(System.currentTimeMillis());
                                if (failed.isEmpty()) {
                                    status = BackupHistory.Status.COMPLETED_WITH_ISSUES;
                                } else {
                                    status = BackupHistory.Status.COMPLETED_WITH_ISSUES;
                                }
                                long totalBytes6 = summary3.getTotalBytes();
                                int skippedFiles6 = summary3.getSkippedFiles();
                                Iterable $this$map$iv3 = summary3.getSkippedPaths();
                                destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                                while (r10.hasNext()) {
                                    BackupBlobStore.SkippedPath it5 = (BackupBlobStore.SkippedPath) item$iv$iv;
                                    destination$iv$iv2.add(new BackupHistory.SkippedEntry(it5.getPath(), it5.getSize(), (String) null, 4, (DefaultConstructorMarker) null));
                                }
                                objectRef4.element = BackupHistory.Record.copy$default(record4, null, backupId3, 0L, lBoxLong3, status, null, false, totalBytes6, skippedFiles6, (List) destination$iv$iv2, summary3.getPackageFile().getName(), outcomes2, BackupRunController.start$logSnapshot(this.$log), null, 8293, null);
                                BackupRunController backupRunController5 = BackupRunController.INSTANCE;
                                BackupRunController.runJob = null;
                                BackupRunController._statusText.setValue(null);
                                this.$historyWriter.close();
                                BackupRunController._isRunning.setValue(Boxing.boxBoolean(false));
                                return Unit.INSTANCE;
                            }
                            if (outcomes.isEmpty()) {
                                List<BackupHistory.LogEntry> list5 = this.$log;
                                String string3 = this.$app.getString(R.string.backup_local_kept);
                                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                BackupRunController.start$note$default(list5, string3, false, false, 12, null);
                            } else {
                                List<BackupHistory.LogEntry> list6 = this.$log;
                                String string4 = this.$app.getString(R.string.backup_result_local_pending);
                                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                                BackupRunController.start$note$default(list6, string4, false, false, 12, null);
                            }
                            outcomes2 = outcomes;
                            summary3 = summary2;
                            BackupRunController._exportReady.setValue(new ExportResult(summary3.getBackupId(), summary3.getPackageFile(), summary3.getTotalBytes(), summary3.getSkippedFiles()));
                            MutableStateFlow mutableStateFlow5 = BackupRunController._lastResult;
                            long totalBytes7 = summary3.getTotalBytes();
                            int skippedFiles7 = summary3.getSkippedFiles();
                            if (i != 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            mutableStateFlow5.setValue(new RunResult(totalBytes7, skippedFiles7, outcomes2, z3, null, 16, null));
                            Iterable $this$filterNotTo$iv$iv4 = outcomes2;
                            destination$iv$iv = new ArrayList();
                            while (r9.hasNext()) {
                                if (!((BackupHistory.DestinationOutcome) element$iv$iv).getSucceeded()) {
                                    destination$iv$iv.add(element$iv$iv);
                                }
                            }
                            failed = (List) destination$iv$iv;
                            if (!failed.isEmpty()) {
                                BackupRunController._errorText.setValue("Saved locally, but delivery failed for: " + CollectionsKt.joinToString$default(failed, ReadableCore.clauseSeparatorKey, null, null, 0, null, new Function1() { // from class: com.openminis.app.backup.BackupRunController$start$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return BackupRunController.C14351.invokeSuspend$lambda$3((BackupHistory.DestinationOutcome) obj2);
                                    }
                                }, 30, null));
                            }
                            Ref.ObjectRef<BackupHistory.Record> objectRef5 = this.$record;
                            BackupHistory.Record record5 = this.$record.element;
                            String backupId4 = summary3.getBackupId();
                            Long lBoxLong4 = Boxing.boxLong(System.currentTimeMillis());
                            if (failed.isEmpty()) {
                                status = BackupHistory.Status.COMPLETED_WITH_ISSUES;
                            } else {
                                status = BackupHistory.Status.COMPLETED_WITH_ISSUES;
                            }
                            long totalBytes8 = summary3.getTotalBytes();
                            int skippedFiles8 = summary3.getSkippedFiles();
                            Iterable $this$map$iv4 = summary3.getSkippedPaths();
                            destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
                            while (r10.hasNext()) {
                                BackupBlobStore.SkippedPath it6 = (BackupBlobStore.SkippedPath) item$iv$iv;
                                destination$iv$iv2.add(new BackupHistory.SkippedEntry(it6.getPath(), it6.getSize(), (String) null, 4, (DefaultConstructorMarker) null));
                            }
                            objectRef5.element = BackupHistory.Record.copy$default(record5, null, backupId4, 0L, lBoxLong4, status, null, false, totalBytes8, skippedFiles8, (List) destination$iv$iv2, summary3.getPackageFile().getName(), outcomes2, BackupRunController.start$logSnapshot(this.$log), null, 8293, null);
                            BackupRunController backupRunController6 = BackupRunController.INSTANCE;
                            BackupRunController.runJob = null;
                            BackupRunController._statusText.setValue(null);
                            this.$historyWriter.close();
                            BackupRunController._isRunning.setValue(Boxing.boxBoolean(false));
                            return Unit.INSTANCE;
                        case 2:
                            $result = obj;
                            BackupExporter.Summary summary4 = (BackupExporter.Summary) this.L$0;
                            ResultKt.throwOnFailure($result);
                            objWithContext2 = $result;
                            summary2 = summary4;
                            outcomes = (List) objWithContext2;
                            List $this$forEach$iv3 = outcomes;
                            list = this.$log;
                            while (r13.hasNext()) {
                                it2 = (BackupHistory.DestinationOutcome) element$iv2;
                                if (it2.getSucceeded()) {
                                    str2 = "Delivered to " + it2.getName();
                                } else {
                                    str2 = "Delivery to " + it2.getName() + " failed: " + it2.getDetail();
                                }
                                if (it2.getSucceeded()) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                BackupRunController.start$note$default(list, str2, z2, false, 8, null);
                                $result = $result;
                            }
                            $result2 = $result;
                            i = 0;
                            if (!outcomes.isEmpty()) {
                                $this$all$iv = outcomes;
                                if ($this$all$iv instanceof Collection) {
                                    it = $this$all$iv.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            element$iv = it.next();
                                            if (!((BackupHistory.DestinationOutcome) element$iv).getSucceeded()) {
                                                z = false;
                                            }
                                        } else {
                                            z = true;
                                        }
                                    }
                                } else {
                                    it = $this$all$iv.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            element$iv = it.next();
                                            if (!((BackupHistory.DestinationOutcome) element$iv).getSucceeded()) {
                                                z = false;
                                            }
                                        } else {
                                            z = true;
                                        }
                                    }
                                }
                                if (z) {
                                    freed = summary2.getPackageFile().length();
                                    this.L$0 = summary2;
                                    this.L$1 = outcomes;
                                    this.I$0 = 0;
                                    this.J$0 = freed;
                                    this.label = 3;
                                    objWithContext3 = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass3(summary2, null), this);
                                    if (objWithContext3 == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    $result3 = objWithContext3;
                                    i2 = 0;
                                    r3 = $result2;
                                    if (((Boolean) $result3).booleanValue()) {
                                        String msg3 = this.$app.getString(R.string.backup_local_removed, BackupRunController.INSTANCE.humanBytesPlain$app_githubDebug(freed));
                                        Intrinsics.checkNotNullExpressionValue(msg3, "getString(...)");
                                        AppLogger.INSTANCE.info(BackupRunController.TAG, "[Backup] " + msg3);
                                        BackupRunController.start$note$default(this.$log, msg3, false, false, 12, null);
                                        outcomes2 = outcomes;
                                        summary3 = summary2;
                                        i = 1;
                                    } else {
                                        i = i2;
                                        outcomes2 = outcomes;
                                        summary3 = summary2;
                                    }
                                }
                                BackupRunController._exportReady.setValue(new ExportResult(summary3.getBackupId(), summary3.getPackageFile(), summary3.getTotalBytes(), summary3.getSkippedFiles()));
                                MutableStateFlow mutableStateFlow6 = BackupRunController._lastResult;
                                long totalBytes9 = summary3.getTotalBytes();
                                int skippedFiles9 = summary3.getSkippedFiles();
                                if (i != 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                mutableStateFlow6.setValue(new RunResult(totalBytes9, skippedFiles9, outcomes2, z3, null, 16, null));
                                Iterable $this$filterNotTo$iv$iv5 = outcomes2;
                                destination$iv$iv = new ArrayList();
                                while (r9.hasNext()) {
                                    if (!((BackupHistory.DestinationOutcome) element$iv$iv).getSucceeded()) {
                                        destination$iv$iv.add(element$iv$iv);
                                    }
                                }
                                failed = (List) destination$iv$iv;
                                if (!failed.isEmpty()) {
                                    BackupRunController._errorText.setValue("Saved locally, but delivery failed for: " + CollectionsKt.joinToString$default(failed, ReadableCore.clauseSeparatorKey, null, null, 0, null, new Function1() { // from class: com.openminis.app.backup.BackupRunController$start$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return BackupRunController.C14351.invokeSuspend$lambda$3((BackupHistory.DestinationOutcome) obj2);
                                        }
                                    }, 30, null));
                                }
                                Ref.ObjectRef<BackupHistory.Record> objectRef6 = this.$record;
                                BackupHistory.Record record6 = this.$record.element;
                                String backupId5 = summary3.getBackupId();
                                Long lBoxLong5 = Boxing.boxLong(System.currentTimeMillis());
                                if (failed.isEmpty()) {
                                    status = BackupHistory.Status.COMPLETED_WITH_ISSUES;
                                } else {
                                    status = BackupHistory.Status.COMPLETED_WITH_ISSUES;
                                }
                                long totalBytes10 = summary3.getTotalBytes();
                                int skippedFiles10 = summary3.getSkippedFiles();
                                Iterable $this$map$iv5 = summary3.getSkippedPaths();
                                destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv5, 10));
                                while (r10.hasNext()) {
                                    BackupBlobStore.SkippedPath it7 = (BackupBlobStore.SkippedPath) item$iv$iv;
                                    destination$iv$iv2.add(new BackupHistory.SkippedEntry(it7.getPath(), it7.getSize(), (String) null, 4, (DefaultConstructorMarker) null));
                                }
                                objectRef6.element = BackupHistory.Record.copy$default(record6, null, backupId5, 0L, lBoxLong5, status, null, false, totalBytes10, skippedFiles10, (List) destination$iv$iv2, summary3.getPackageFile().getName(), outcomes2, BackupRunController.start$logSnapshot(this.$log), null, 8293, null);
                                BackupRunController backupRunController7 = BackupRunController.INSTANCE;
                                BackupRunController.runJob = null;
                                BackupRunController._statusText.setValue(null);
                                this.$historyWriter.close();
                                BackupRunController._isRunning.setValue(Boxing.boxBoolean(false));
                                return Unit.INSTANCE;
                            }
                            if (outcomes.isEmpty()) {
                                List<BackupHistory.LogEntry> list7 = this.$log;
                                String string5 = this.$app.getString(R.string.backup_local_kept);
                                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                                BackupRunController.start$note$default(list7, string5, false, false, 12, null);
                            } else {
                                List<BackupHistory.LogEntry> list8 = this.$log;
                                String string6 = this.$app.getString(R.string.backup_result_local_pending);
                                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                                BackupRunController.start$note$default(list8, string6, false, false, 12, null);
                            }
                            outcomes2 = outcomes;
                            summary3 = summary2;
                            BackupRunController._exportReady.setValue(new ExportResult(summary3.getBackupId(), summary3.getPackageFile(), summary3.getTotalBytes(), summary3.getSkippedFiles()));
                            MutableStateFlow mutableStateFlow7 = BackupRunController._lastResult;
                            long totalBytes11 = summary3.getTotalBytes();
                            int skippedFiles11 = summary3.getSkippedFiles();
                            if (i != 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            mutableStateFlow7.setValue(new RunResult(totalBytes11, skippedFiles11, outcomes2, z3, null, 16, null));
                            Iterable $this$filterNotTo$iv$iv6 = outcomes2;
                            destination$iv$iv = new ArrayList();
                            while (r9.hasNext()) {
                                if (!((BackupHistory.DestinationOutcome) element$iv$iv).getSucceeded()) {
                                    destination$iv$iv.add(element$iv$iv);
                                }
                            }
                            failed = (List) destination$iv$iv;
                            if (!failed.isEmpty()) {
                                BackupRunController._errorText.setValue("Saved locally, but delivery failed for: " + CollectionsKt.joinToString$default(failed, ReadableCore.clauseSeparatorKey, null, null, 0, null, new Function1() { // from class: com.openminis.app.backup.BackupRunController$start$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return BackupRunController.C14351.invokeSuspend$lambda$3((BackupHistory.DestinationOutcome) obj2);
                                    }
                                }, 30, null));
                            }
                            Ref.ObjectRef<BackupHistory.Record> objectRef7 = this.$record;
                            BackupHistory.Record record7 = this.$record.element;
                            String backupId6 = summary3.getBackupId();
                            Long lBoxLong6 = Boxing.boxLong(System.currentTimeMillis());
                            if (failed.isEmpty()) {
                                status = BackupHistory.Status.COMPLETED_WITH_ISSUES;
                            } else {
                                status = BackupHistory.Status.COMPLETED_WITH_ISSUES;
                            }
                            long totalBytes12 = summary3.getTotalBytes();
                            int skippedFiles12 = summary3.getSkippedFiles();
                            Iterable $this$map$iv6 = summary3.getSkippedPaths();
                            destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv6, 10));
                            while (r10.hasNext()) {
                                BackupBlobStore.SkippedPath it8 = (BackupBlobStore.SkippedPath) item$iv$iv;
                                destination$iv$iv2.add(new BackupHistory.SkippedEntry(it8.getPath(), it8.getSize(), (String) null, 4, (DefaultConstructorMarker) null));
                            }
                            objectRef7.element = BackupHistory.Record.copy$default(record7, null, backupId6, 0L, lBoxLong6, status, null, false, totalBytes12, skippedFiles12, (List) destination$iv$iv2, summary3.getPackageFile().getName(), outcomes2, BackupRunController.start$logSnapshot(this.$log), null, 8293, null);
                            BackupRunController backupRunController8 = BackupRunController.INSTANCE;
                            BackupRunController.runJob = null;
                            BackupRunController._statusText.setValue(null);
                            this.$historyWriter.close();
                            BackupRunController._isRunning.setValue(Boxing.boxBoolean(false));
                            return Unit.INSTANCE;
                        case 3:
                            $result3 = obj;
                            freed = this.J$0;
                            int i3 = this.I$0;
                            outcomes = (List) this.L$1;
                            summary2 = (BackupExporter.Summary) this.L$0;
                            try {
                                ResultKt.throwOnFailure($result3);
                                i2 = i3;
                                r3 = $result3;
                                if (((Boolean) $result3).booleanValue()) {
                                    String msg4 = this.$app.getString(R.string.backup_local_removed, BackupRunController.INSTANCE.humanBytesPlain$app_githubDebug(freed));
                                    Intrinsics.checkNotNullExpressionValue(msg4, "getString(...)");
                                    AppLogger.INSTANCE.info(BackupRunController.TAG, "[Backup] " + msg4);
                                    BackupRunController.start$note$default(this.$log, msg4, false, false, 12, null);
                                    outcomes2 = outcomes;
                                    summary3 = summary2;
                                    i = 1;
                                } else {
                                    i = i2;
                                    outcomes2 = outcomes;
                                    summary3 = summary2;
                                }
                                BackupRunController._exportReady.setValue(new ExportResult(summary3.getBackupId(), summary3.getPackageFile(), summary3.getTotalBytes(), summary3.getSkippedFiles()));
                                MutableStateFlow mutableStateFlow8 = BackupRunController._lastResult;
                                long totalBytes13 = summary3.getTotalBytes();
                                int skippedFiles13 = summary3.getSkippedFiles();
                                if (i != 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                mutableStateFlow8.setValue(new RunResult(totalBytes13, skippedFiles13, outcomes2, z3, null, 16, null));
                                Iterable $this$filterNotTo$iv$iv7 = outcomes2;
                                destination$iv$iv = new ArrayList();
                                while (r9.hasNext()) {
                                    if (!((BackupHistory.DestinationOutcome) element$iv$iv).getSucceeded()) {
                                        destination$iv$iv.add(element$iv$iv);
                                    }
                                }
                                failed = (List) destination$iv$iv;
                                if (!failed.isEmpty()) {
                                    BackupRunController._errorText.setValue("Saved locally, but delivery failed for: " + CollectionsKt.joinToString$default(failed, ReadableCore.clauseSeparatorKey, null, null, 0, null, new Function1() { // from class: com.openminis.app.backup.BackupRunController$start$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return BackupRunController.C14351.invokeSuspend$lambda$3((BackupHistory.DestinationOutcome) obj2);
                                        }
                                    }, 30, null));
                                }
                                Ref.ObjectRef<BackupHistory.Record> objectRef8 = this.$record;
                                BackupHistory.Record record8 = this.$record.element;
                                String backupId7 = summary3.getBackupId();
                                Long lBoxLong7 = Boxing.boxLong(System.currentTimeMillis());
                                if (failed.isEmpty()) {
                                    status = BackupHistory.Status.COMPLETED_WITH_ISSUES;
                                } else {
                                    status = BackupHistory.Status.COMPLETED_WITH_ISSUES;
                                }
                                long totalBytes14 = summary3.getTotalBytes();
                                int skippedFiles14 = summary3.getSkippedFiles();
                                Iterable $this$map$iv7 = summary3.getSkippedPaths();
                                destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv7, 10));
                                while (r10.hasNext()) {
                                    BackupBlobStore.SkippedPath it9 = (BackupBlobStore.SkippedPath) item$iv$iv;
                                    destination$iv$iv2.add(new BackupHistory.SkippedEntry(it9.getPath(), it9.getSize(), (String) null, 4, (DefaultConstructorMarker) null));
                                }
                                objectRef8.element = BackupHistory.Record.copy$default(record8, null, backupId7, 0L, lBoxLong7, status, null, false, totalBytes14, skippedFiles14, (List) destination$iv$iv2, summary3.getPackageFile().getName(), outcomes2, BackupRunController.start$logSnapshot(this.$log), null, 8293, null);
                                break;
                            } catch (CancellationException e8) {
                                e3 = e8;
                                AppLogger.INSTANCE.info(BackupRunController.TAG, "[Backup] export cancelled by user");
                                BackupRunController.start$note$default(this.$log, "stopped", true, false, 8, null);
                                this.$record.element = BackupHistory.Record.copy$default(this.$record.element, null, null, 0L, Boxing.boxLong(System.currentTimeMillis()), BackupHistory.Status.FAILED, null, false, 0L, 0, null, null, null, BackupRunController.start$logSnapshot(this.$log), "stopped", 4071, null);
                                throw e3;
                            } catch (Exception e9) {
                                e2 = e9;
                                AppLogger.INSTANCE.error(BackupRunController.TAG, "[Backup] export failed: " + e2.getMessage());
                                MutableStateFlow mutableStateFlow9 = BackupRunController._errorText;
                                message = e2.getMessage();
                                if (message == null) {
                                    message = "Backup failed.";
                                }
                                mutableStateFlow9.setValue(message);
                                List<BackupHistory.LogEntry> list9 = this.$log;
                                message2 = e2.getMessage();
                                if (message2 == null) {
                                    str = "Backup failed.";
                                } else {
                                    str = message2;
                                }
                                BackupRunController.start$note$default(list9, str, true, false, 8, null);
                                Ref.ObjectRef<BackupHistory.Record> objectRef9 = this.$record;
                                BackupHistory.Record record9 = this.$record.element;
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                objectRef9.element = BackupHistory.Record.copy$default(record9, null, null, 0L, Boxing.boxLong(jCurrentTimeMillis2), BackupHistory.Status.FAILED, null, false, 0L, 0, null, null, null, BackupRunController.start$logSnapshot(this.$log), e2.getMessage(), 4071, null);
                            }
                            BackupRunController backupRunController9 = BackupRunController.INSTANCE;
                            BackupRunController.runJob = null;
                            BackupRunController._statusText.setValue(null);
                            this.$historyWriter.close();
                            BackupRunController._isRunning.setValue(Boxing.boxBoolean(false));
                            return Unit.INSTANCE;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Throwable th3) {
                    e = th3;
                }
            } catch (CancellationException e10) {
                e3 = e10;
            } catch (Exception e11) {
                e2 = e11;
            } catch (Throwable th4) {
                e = th4;
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.backup.BackupRunController$start$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: BackupRunController.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.backup.BackupRunController$start$1$3", f = "BackupRunController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
            final /* synthetic */ BackupExporter.Summary $summary;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(BackupExporter.Summary summary, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$summary = summary;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.$summary, continuation);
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
                        return Boxing.boxBoolean(this.$summary.getPackageFile().delete());
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invokeSuspend$lambda$3(BackupHistory.DestinationOutcome it) {
            String name = it.getName();
            String detail = it.getDetail();
            if (detail == null) {
                detail = "failed";
            }
            return name + ": " + detail;
        }
    }

    public final void saveTo(Context context, Uri target) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(target, "target");
        ExportResult ready = _exportReady.getValue();
        if (ready == null) {
            return;
        }
        Context app = context.getApplicationContext();
        if (_saveState.getValue() instanceof SaveState.Saving) {
            return;
        }
        _saveState.setValue(new SaveState.Saving(0));
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass1(app, target, ready, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.backup.BackupRunController$saveTo$1, reason: invalid class name */
    /* JADX INFO: compiled from: BackupRunController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.backup.BackupRunController$saveTo$1", f = "BackupRunController.kt", i = {0}, l = {363}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $app;
        final /* synthetic */ ExportResult $ready;
        final /* synthetic */ Uri $target;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, Uri uri, ExportResult exportResult, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$app = context;
            this.$target = uri;
            this.$ready = exportResult;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$app, this.$target, this.$ready, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        CoroutineScope $this$launch = (CoroutineScope) this.L$0;
                        this.L$0 = $this$launch;
                        this.label = 1;
                        if (BuildersKt.withContext(Dispatchers.getIO(), new C01781(this.$app, this.$ready, this.$target, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                BackupRunController backupRunController = BackupRunController.INSTANCE;
                Context context = this.$app;
                Intrinsics.checkNotNull(context);
                String name = backupRunController.displayName(context, this.$target);
                if (name == null) {
                    name = this.$ready.getPackageFile().getName();
                }
                MutableStateFlow mutableStateFlow = BackupRunController._saveState;
                Intrinsics.checkNotNull(name);
                mutableStateFlow.setValue(new SaveState.Saved(name));
                MutableStateFlow mutableStateFlow2 = BackupRunController._lastResult;
                RunResult runResult = (RunResult) BackupRunController._lastResult.getValue();
                mutableStateFlow2.setValue(runResult != null ? RunResult.copy$default(runResult, 0L, 0, null, false, name, 15, null) : null);
                BackupRunController backupRunController2 = BackupRunController.INSTANCE;
                Context context2 = this.$app;
                Intrinsics.checkNotNull(context2);
                backupRunController2.recordSavedToDevice(context2, this.$ready.getBackupId(), name);
                AppLogger.INSTANCE.info(BackupRunController.TAG, "[Backup] saved to device as " + name);
            } catch (Exception e) {
                AppLogger.INSTANCE.error(BackupRunController.TAG, "[Backup] save to device failed: " + e.getMessage());
                Context context3 = this.$app;
                Uri uri = this.$target;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Result.m13175constructorimpl(Boxing.boxBoolean(DocumentsContract.deleteDocument(context3.getContentResolver(), uri)));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                MutableStateFlow mutableStateFlow3 = BackupRunController._saveState;
                String message = e.getMessage();
                if (message == null) {
                    message = e.getClass().getSimpleName();
                }
                Intrinsics.checkNotNull(message);
                mutableStateFlow3.setValue(new SaveState.Failed(message));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.openminis.app.backup.BackupRunController$saveTo$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: BackupRunController.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.backup.BackupRunController$saveTo$1$1", f = "BackupRunController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01781 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Context $app;
            final /* synthetic */ ExportResult $ready;
            final /* synthetic */ Uri $target;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01781(Context context, ExportResult exportResult, Uri uri, Continuation<? super C01781> continuation) {
                super(2, continuation);
                this.$app = context;
                this.$ready = exportResult;
                this.$target = uri;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01781(this.$app, this.$ready, this.$target, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C01781) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws FileNotFoundException {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        BackupRunController backupRunController = BackupRunController.INSTANCE;
                        Context context = this.$app;
                        Intrinsics.checkNotNull(context);
                        backupRunController.copyWithProgress$app_githubDebug(context, this.$ready.getPackageFile(), this.$target, new Function1() { // from class: com.openminis.app.backup.BackupRunController$saveTo$1$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return BackupRunController.AnonymousClass1.C01781.invokeSuspend$lambda$0(((Integer) obj2).intValue());
                            }
                        });
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0(int pct) {
                BackupRunController._saveState.setValue(new SaveState.Saving(pct));
                return Unit.INSTANCE;
            }
        }
    }

    private final void writeHistory(BackupHistory history, BackupHistory.Record record) {
        history.upsert(record);
        _historyVersion.setValue(Long.valueOf(_historyVersion.getValue().longValue() + 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordSavedToDevice(Context context, String backupId, String name) {
        Object element$iv;
        BackupHistory.Record it;
        if (backupId.length() == 0) {
            return;
        }
        BackupHistory history = BackupHistory.INSTANCE.get(context);
        Iterable $this$firstOrNull$iv = history.records();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            } else {
                element$iv = it2.next();
                it = (BackupHistory.Record) element$iv;
            }
        } while (!Intrinsics.areEqual(it.getBackupId(), backupId));
        BackupHistory.Record rec = (BackupHistory.Record) element$iv;
        if (rec == null) {
            return;
        }
        String line = context.getString(R.string.backup_saved_to_device_log, name);
        Intrinsics.checkNotNullExpressionValue(line, "getString(...)");
        writeHistory(history, BackupHistory.Record.copy$default(rec, null, null, 0L, null, null, null, false, 0L, 0, null, null, null, CollectionsKt.plus((Collection<? extends BackupHistory.LogEntry>) rec.getLog(), new BackupHistory.LogEntry(System.currentTimeMillis(), line, false, false, 8, (DefaultConstructorMarker) null)), null, 12287, null));
    }

    public final void copyWithProgress$app_githubDebug(Context context, File source, Uri target, Function1<? super Integer, Unit> onPercent) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(onPercent, "onPercent");
        long total = source.length();
        OutputStream out = context.getContentResolver().openOutputStream(target, "w");
        if (out == null) {
            throw new IllegalStateException("Could not open the chosen location for writing.");
        }
        OutputStream outputStream = out;
        try {
            OutputStream sink = outputStream;
            FileInputStream fileInputStream = new FileInputStream(source);
            try {
                FileInputStream input = fileInputStream;
                int pct = 0;
                byte[] buf = new byte[65536];
                long copied = 0;
                int lastPct = -1;
                while (true) {
                    int n = input.read(buf);
                    FileInputStream input2 = input;
                    if (n >= 0) {
                        sink.write(buf, 0, n);
                        int i = pct;
                        byte[] buf2 = buf;
                        copied += (long) n;
                        int pct2 = total > 0 ? (int) ((((long) 100) * copied) / total) : 100;
                        if (pct2 != lastPct) {
                            lastPct = pct2;
                            onPercent.invoke(Integer.valueOf(pct2));
                        }
                        pct = i;
                        input = input2;
                        buf = buf2;
                    } else {
                        sink.flush();
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(fileInputStream, null);
                        Unit unit2 = Unit.INSTANCE;
                        CloseableKt.closeFinally(outputStream, null);
                        return;
                    }
                    try {
                        throw th;
                    } catch (Throwable th) {
                        CloseableKt.closeFinally(outputStream, th);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(fileInputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String displayName(Context context, Uri uri) {
        Object objM13175constructorimpl;
        String string;
        try {
            Result.Companion companion = Result.INSTANCE;
            BackupRunController backupRunController = this;
            Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
            if (cursorQuery != null) {
                Cursor cursor = cursorQuery;
                try {
                    Cursor c = cursor;
                    string = c.moveToFirst() ? c.getString(0) : null;
                    CloseableKt.closeFinally(cursor, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(cursor, th);
                        throw th2;
                    }
                }
            } else {
                string = null;
            }
            objM13175constructorimpl = Result.m13175constructorimpl(string);
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
        return (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ List deliverToDestinations$default(BackupRunController backupRunController, Context context, File file, String str, Function0 function0, Function2 function2, int i, Object obj) {
        Function0 function1;
        if ((i & 8) == 0) {
            function1 = function0;
        } else {
            function1 = new Function0() { // from class: com.openminis.app.backup.BackupRunController$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(BackupRunController.deliverToDestinations$lambda$10());
                }
            };
        }
        return backupRunController.deliverToDestinations(context, file, str, function1, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean deliverToDestinations$lambda$10() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:67:0x01b1  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final List<BackupHistory.DestinationOutcome> deliverToDestinations(Context context, File packageFile, String backupId, Function0<Boolean> isCancelled, final Function2<? super String, ? super Boolean, Unit> onProgress) {
        boolean z;
        String message;
        RcloneRemoteStore store = new RcloneRemoteStore(context);
        List<RcloneRemoteStore.Remote> enabledRemotes = store.getEnabledRemotes();
        if (enabledRemotes.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        List<RcloneRemoteStore.Remote> $this$any$iv = enabledRemotes;
        boolean z2 = false;
        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    RcloneRemoteStore.Remote it2 = (RcloneRemoteStore.Remote) element$iv;
                    if (!RcloneRemoteStore.INSTANCE.isLocalFolder(it2.getBackend())) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            store.syncToRclone();
        }
        RcloneChunkedUpload uploader = new RcloneChunkedUpload(context);
        LocalFolderDelivery localDelivery = new LocalFolderDelivery(context);
        List outcomes = new ArrayList();
        for (final RcloneRemoteStore.Remote remote : enabledRemotes) {
            boolean zBooleanValue = isCancelled.invoke().booleanValue();
            String str = TAG;
            if (zBooleanValue) {
                AppLogger.INSTANCE.info(TAG, "[Backup] delivery stopped before '" + remote.getName() + "'");
                break;
            }
            try {
                onProgress.invoke("Sending to " + remote.getName() + ToolTextTail.ELLIPSIS, Boolean.valueOf(z2));
                try {
                    if (RcloneRemoteStore.INSTANCE.isLocalFolder(remote.getBackend())) {
                        try {
                            String treeUri = remote.getParams().get(RcloneRemoteStore.PARAM_TREE_URI);
                            if (treeUri == null) {
                                treeUri = "";
                            }
                            if (treeUri.length() == 0 ? true : z2) {
                                throw new IllegalStateException("This folder destination is missing its location.");
                            }
                            final PercentGate gate = new PercentGate(0L, null, 3, null);
                            try {
                                localDelivery.deliver(packageFile, treeUri, isCancelled, new Function2() { // from class: com.openminis.app.backup.BackupRunController$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return BackupRunController.deliverToDestinations$lambda$12(gate, onProgress, remote, ((Long) obj).longValue(), ((Long) obj2).longValue());
                                    }
                                });
                            } catch (Exception e) {
                                e = e;
                                str = TAG;
                                remote = remote;
                            }
                            e = e;
                        } catch (Exception e2) {
                            e = e2;
                        }
                        str = TAG;
                        remote = remote;
                        AppLogger.INSTANCE.error(str, "[Backup] delivery to " + remote.getName() + " failed: " + e.getMessage());
                        String name = remote.getName();
                        message = e.getMessage();
                        if (message == null) {
                            message = "failed";
                        }
                        outcomes.add(new BackupHistory.DestinationOutcome(name, false, message, remote.getBackend(), remote.getPath()));
                        z2 = false;
                    } else {
                        try {
                            uploader.upload(packageFile, remote, backupId, isCancelled, new Function1() { // from class: com.openminis.app.backup.BackupRunController$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return BackupRunController.deliverToDestinations$lambda$13(onProgress, remote, (RcloneChunkedUpload.Progress) obj);
                                }
                            });
                        } catch (Exception e3) {
                            e = e3;
                            str = TAG;
                            remote = remote;
                        }
                    }
                    outcomes.add(new BackupHistory.DestinationOutcome(remote.getName(), true, (String) null, remote.getBackend(), remote.getPath(), 4, (DefaultConstructorMarker) null));
                    z2 = false;
                } catch (Exception e4) {
                    e = e4;
                    AppLogger.INSTANCE.error(str, "[Backup] delivery to " + remote.getName() + " failed: " + e.getMessage());
                    String name2 = remote.getName();
                    message = e.getMessage();
                    if (message == null) {
                        message = "failed";
                    }
                    outcomes.add(new BackupHistory.DestinationOutcome(name2, false, message, remote.getBackend(), remote.getPath()));
                    z2 = false;
                }
            } catch (Exception e5) {
                e = e5;
            }
        }
        return outcomes;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deliverToDestinations$lambda$12(PercentGate $gate, Function2 $onProgress, RcloneRemoteStore.Remote $remote, long sent, long total) {
        long pct = total > 0 ? (((long) 100) * sent) / total : 0L;
        if ($gate.admit((int) pct)) {
            $onProgress.invoke("Saving to " + $remote.getName() + "… " + pct + "%", true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deliverToDestinations$lambda$13(Function2 $onProgress, RcloneRemoteStore.Remote $remote, RcloneChunkedUpload.Progress p) {
        Intrinsics.checkNotNullParameter(p, "p");
        long pct = p.getTotalBytes() > 0 ? (p.getBytesSent() * ((long) 100)) / p.getTotalBytes() : 0L;
        $onProgress.invoke("Sending to " + $remote.getName() + "… " + pct + "%", true);
        return Unit.INSTANCE;
    }

    public final String humanBytesPlain$app_githubDebug(long bytes) {
        if (bytes >= 1000000000) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.US, "%.1f GB", Arrays.copyOf(new Object[]{Double.valueOf(bytes / 1.0E9d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        if (bytes >= 1000000) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str2 = String.format(Locale.US, "%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(bytes / 1000000.0d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }
        if (bytes < 1000) {
            return bytes + " B";
        }
        StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
        String str3 = String.format(Locale.US, "%.0f kB", Arrays.copyOf(new Object[]{Double.valueOf(bytes / 1000.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        return str3;
    }
}
