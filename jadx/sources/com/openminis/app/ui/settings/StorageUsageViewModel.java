package com.openminis.app.ui.settings;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.data.session.OrphanedSessionFiles;
import com.openminis.app.data.session.SessionStorage;
import com.openminis.app.data.session.SessionTree;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.service.SessionActivityTracker;
import com.openminis.app.ui.navigation.Routes;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: StorageUsageViewModel.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0001\u0018\u0000 @2\u00020\u0001:\u0003>?@B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010 \u001a\u00020!H\u0002J\u0006\u0010\"\u001a\u00020!J\u0006\u0010#\u001a\u00020!J\u001e\u0010$\u001a\u00020!2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020(J\u000e\u0010*\u001a\b\u0012\u0004\u0012\u00020&0+H\u0002J\u000e\u0010,\u001a\u00020-H\u0082@¢\u0006\u0002\u0010.J\u001a\u0010/\u001a\u00020!2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020!01J\u0006\u00102\u001a\u00020!J\u0006\u00103\u001a\u00020!J\u0006\u00104\u001a\u00020!J\u0012\u00105\u001a\u00020!2\n\b\u0002\u00106\u001a\u0004\u0018\u00010&J\u0006\u00107\u001a\u00020!J\u000e\u00108\u001a\u00020!2\u0006\u00109\u001a\u00020&J\u0006\u0010:\u001a\u00020!J\u0006\u0010;\u001a\u00020!J\u0006\u0010<\u001a\u00020!J\u0006\u0010=\u001a\u00020!R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\b\u001a\n \t*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0016\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006A"}, d2 = {"Lcom/openminis/app/ui/settings/StorageUsageViewModel;", "Landroidx/lifecycle/ViewModel;", "context", "Landroid/content/Context;", "repo", "Lcom/openminis/app/data/repository/ChatRepository;", "<init>", "(Landroid/content/Context;Lcom/openminis/app/data/repository/ChatRepository;)V", "appContext", "kotlin.jvm.PlatformType", "Landroid/content/Context;", Routes.STORAGE, "Lcom/openminis/app/data/session/SessionStorage;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/openminis/app/ui/settings/StorageUsageViewModel$UiState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "orphans", "Lcom/openminis/app/data/session/OrphanedSessionFiles;", "_orphanResult", "Lcom/openminis/app/data/session/OrphanedSessionFiles$Result;", "orphanResult", "getOrphanResult", "_result", "Lcom/openminis/app/ui/settings/StorageUsageViewModel$BatchResult;", "result", "getResult", "shellStale", "", "scanAll", "", "onListShown", "onRootfsOpened", "onSessionMeasured", "sessionId", "", "minisSize", "", "mediaSize", "sessionsInUse", "", "scanOrphans", "Lcom/openminis/app/data/session/OrphanedSessionFiles$Scan;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "previewOrphanCleanup", "onResult", "Lkotlin/Function1;", "cleanOrphans", "consumeOrphanResult", "clearLogsAndCaches", "startSelecting", "initial", "stopSelecting", "toggle", "id", "toggleSelectAll", "clearSelectedFiles", "deleteSelected", "consumeResult", "UiState", "BatchResult", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StorageUsageViewModel extends ViewModel {
    private static final String TAG = "StorageUsage";
    private final MutableStateFlow<OrphanedSessionFiles.Result> _orphanResult;
    private final MutableStateFlow<BatchResult> _result;
    private final MutableStateFlow<UiState> _state;
    private final Context appContext;
    private final StateFlow<OrphanedSessionFiles.Result> orphanResult;
    private final OrphanedSessionFiles orphans;
    private final ChatRepository repo;
    private final StateFlow<BatchResult> result;
    private boolean shellStale;
    private final StateFlow<UiState> state;
    private final SessionStorage storage;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public StorageUsageViewModel(Context context, ChatRepository repo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(repo, "repo");
        this.repo = repo;
        this.appContext = context.getApplicationContext();
        File filesDir = this.appContext.getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
        this.storage = new SessionStorage(filesDir);
        this._state = StateFlowKt.MutableStateFlow(new UiState(false, 0L, 0L, 0L, null, false, 0L, false, false, null, false, 2047, null));
        this.state = FlowKt.asStateFlow(this._state);
        this.orphans = new OrphanedSessionFiles(this.storage);
        this._orphanResult = StateFlowKt.MutableStateFlow(null);
        this.orphanResult = FlowKt.asStateFlow(this._orphanResult);
        this._result = StateFlowKt.MutableStateFlow(null);
        this.result = FlowKt.asStateFlow(this._result);
        scanAll();
    }

    /* JADX INFO: compiled from: StorageUsageViewModel.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\"\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u0083\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0003HÆ\u0001J\u0013\u00101\u001a\u00020\u00032\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0015R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0011\u0010!\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\"\u0010\u0017R\u0011\u0010#\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b$\u0010\u0017¨\u00066"}, d2 = {"Lcom/openminis/app/ui/settings/StorageUsageViewModel$UiState;", "", "isLoading", "", "shellSize", "", "dbSize", "logsCachesSize", "rows", "", "Lcom/openminis/app/ui/settings/SessionStorageInfo;", "isClearingLogs", "orphanBytes", "isCleaningOrphans", "selecting", "selectedIds", "", "", "batchBusy", "<init>", "(ZJJJLjava/util/List;ZJZZLjava/util/Set;Z)V", "()Z", "getShellSize", "()J", "getDbSize", "getLogsCachesSize", "getRows", "()Ljava/util/List;", "getOrphanBytes", "getSelecting", "getSelectedIds", "()Ljava/util/Set;", "getBatchBusy", "totalSessionSize", "getTotalSessionSize", "selectedSize", "getSelectedSize", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UiState {
        public static final int $stable = 8;
        private final boolean batchBusy;
        private final long dbSize;
        private final boolean isCleaningOrphans;
        private final boolean isClearingLogs;
        private final boolean isLoading;
        private final long logsCachesSize;
        private final long orphanBytes;
        private final List<SessionStorageInfo> rows;
        private final Set<String> selectedIds;
        private final boolean selecting;
        private final long shellSize;

        public UiState() {
            this(false, 0L, 0L, 0L, null, false, 0L, false, false, null, false, 2047, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UiState copy$default(UiState uiState, boolean z, long j, long j2, long j3, List list, boolean z2, long j4, boolean z3, boolean z4, Set set, boolean z5, int i, Object obj) {
            return uiState.copy((i & 1) != 0 ? uiState.isLoading : z, (i & 2) != 0 ? uiState.shellSize : j, (i & 4) != 0 ? uiState.dbSize : j2, (i & 8) != 0 ? uiState.logsCachesSize : j3, (i & 16) != 0 ? uiState.rows : list, (i & 32) != 0 ? uiState.isClearingLogs : z2, (i & 64) != 0 ? uiState.orphanBytes : j4, (i & 128) != 0 ? uiState.isCleaningOrphans : z3, (i & 256) != 0 ? uiState.selecting : z4, (i & 512) != 0 ? uiState.selectedIds : set, (i & 1024) != 0 ? uiState.batchBusy : z5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsLoading() {
            return this.isLoading;
        }

        public final Set<String> component10() {
            return this.selectedIds;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final boolean getBatchBusy() {
            return this.batchBusy;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getShellSize() {
            return this.shellSize;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getDbSize() {
            return this.dbSize;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getLogsCachesSize() {
            return this.logsCachesSize;
        }

        public final List<SessionStorageInfo> component5() {
            return this.rows;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getIsClearingLogs() {
            return this.isClearingLogs;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final long getOrphanBytes() {
            return this.orphanBytes;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getIsCleaningOrphans() {
            return this.isCleaningOrphans;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final boolean getSelecting() {
            return this.selecting;
        }

        public final UiState copy(boolean isLoading, long shellSize, long dbSize, long logsCachesSize, List<SessionStorageInfo> rows, boolean isClearingLogs, long orphanBytes, boolean isCleaningOrphans, boolean selecting, Set<String> selectedIds, boolean batchBusy) {
            Intrinsics.checkNotNullParameter(rows, "rows");
            Intrinsics.checkNotNullParameter(selectedIds, "selectedIds");
            return new UiState(isLoading, shellSize, dbSize, logsCachesSize, rows, isClearingLogs, orphanBytes, isCleaningOrphans, selecting, selectedIds, batchBusy);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UiState)) {
                return false;
            }
            UiState uiState = (UiState) other;
            return this.isLoading == uiState.isLoading && this.shellSize == uiState.shellSize && this.dbSize == uiState.dbSize && this.logsCachesSize == uiState.logsCachesSize && Intrinsics.areEqual(this.rows, uiState.rows) && this.isClearingLogs == uiState.isClearingLogs && this.orphanBytes == uiState.orphanBytes && this.isCleaningOrphans == uiState.isCleaningOrphans && this.selecting == uiState.selecting && Intrinsics.areEqual(this.selectedIds, uiState.selectedIds) && this.batchBusy == uiState.batchBusy;
        }

        public int hashCode() {
            return (((((((((((((((((((Boolean.hashCode(this.isLoading) * 31) + Long.hashCode(this.shellSize)) * 31) + Long.hashCode(this.dbSize)) * 31) + Long.hashCode(this.logsCachesSize)) * 31) + this.rows.hashCode()) * 31) + Boolean.hashCode(this.isClearingLogs)) * 31) + Long.hashCode(this.orphanBytes)) * 31) + Boolean.hashCode(this.isCleaningOrphans)) * 31) + Boolean.hashCode(this.selecting)) * 31) + this.selectedIds.hashCode()) * 31) + Boolean.hashCode(this.batchBusy);
        }

        public String toString() {
            return "UiState(isLoading=" + this.isLoading + ", shellSize=" + this.shellSize + ", dbSize=" + this.dbSize + ", logsCachesSize=" + this.logsCachesSize + ", rows=" + this.rows + ", isClearingLogs=" + this.isClearingLogs + ", orphanBytes=" + this.orphanBytes + ", isCleaningOrphans=" + this.isCleaningOrphans + ", selecting=" + this.selecting + ", selectedIds=" + this.selectedIds + ", batchBusy=" + this.batchBusy + ")";
        }

        public UiState(boolean isLoading, long shellSize, long dbSize, long logsCachesSize, List<SessionStorageInfo> rows, boolean isClearingLogs, long orphanBytes, boolean isCleaningOrphans, boolean selecting, Set<String> selectedIds, boolean batchBusy) {
            Intrinsics.checkNotNullParameter(rows, "rows");
            Intrinsics.checkNotNullParameter(selectedIds, "selectedIds");
            this.isLoading = isLoading;
            this.shellSize = shellSize;
            this.dbSize = dbSize;
            this.logsCachesSize = logsCachesSize;
            this.rows = rows;
            this.isClearingLogs = isClearingLogs;
            this.orphanBytes = orphanBytes;
            this.isCleaningOrphans = isCleaningOrphans;
            this.selecting = selecting;
            this.selectedIds = selectedIds;
            this.batchBusy = batchBusy;
        }

        public /* synthetic */ UiState(boolean z, long j, long j2, long j3, List list, boolean z2, long j4, boolean z3, boolean z4, Set set, boolean z5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? true : z, (i & 2) != 0 ? 0L : j, (i & 4) != 0 ? 0L : j2, (i & 8) != 0 ? 0L : j3, (i & 16) != 0 ? CollectionsKt.emptyList() : list, (i & 32) != 0 ? false : z2, (i & 64) == 0 ? j4 : 0L, (i & 128) != 0 ? false : z3, (i & 256) != 0 ? false : z4, (i & 512) != 0 ? SetsKt.emptySet() : set, (i & 1024) == 0 ? z5 : false);
        }

        public final boolean isLoading() {
            return this.isLoading;
        }

        public final long getShellSize() {
            return this.shellSize;
        }

        public final long getDbSize() {
            return this.dbSize;
        }

        public final long getLogsCachesSize() {
            return this.logsCachesSize;
        }

        public final List<SessionStorageInfo> getRows() {
            return this.rows;
        }

        public final boolean isClearingLogs() {
            return this.isClearingLogs;
        }

        public final long getOrphanBytes() {
            return this.orphanBytes;
        }

        public final boolean isCleaningOrphans() {
            return this.isCleaningOrphans;
        }

        public final boolean getSelecting() {
            return this.selecting;
        }

        public final Set<String> getSelectedIds() {
            return this.selectedIds;
        }

        public final boolean getBatchBusy() {
            return this.batchBusy;
        }

        public final long getTotalSessionSize() {
            return SessionStorageRows.INSTANCE.total(this.rows);
        }

        public final long getSelectedSize() {
            Iterable $this$filter$iv = this.rows;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                SessionStorageInfo it = (SessionStorageInfo) element$iv$iv;
                if (this.selectedIds.contains(it.getId())) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            long totalSize = 0;
            for (SessionStorageInfo it2 : (List) destination$iv$iv) {
                totalSize += it2.getTotalSize();
            }
            return totalSize;
        }
    }

    /* JADX INFO: compiled from: StorageUsageViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/ui/settings/StorageUsageViewModel$BatchResult;", "", "Cleared", "Deleted", "Lcom/openminis/app/ui/settings/StorageUsageViewModel$BatchResult$Cleared;", "Lcom/openminis/app/ui/settings/StorageUsageViewModel$BatchResult$Deleted;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface BatchResult {

        /* JADX INFO: compiled from: StorageUsageViewModel.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/ui/settings/StorageUsageViewModel$BatchResult$Cleared;", "Lcom/openminis/app/ui/settings/StorageUsageViewModel$BatchResult;", Routes.SESSION_LIST, "", "freed", "", "failedPaths", "", "", "<init>", "(IJLjava/util/List;)V", "getSessions", "()I", "getFreed", "()J", "getFailedPaths", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Cleared implements BatchResult {
            public static final int $stable = 8;
            private final List<String> failedPaths;
            private final long freed;
            private final int sessions;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Cleared copy$default(Cleared cleared, int i, long j, List list, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = cleared.sessions;
                }
                if ((i2 & 2) != 0) {
                    j = cleared.freed;
                }
                if ((i2 & 4) != 0) {
                    list = cleared.failedPaths;
                }
                return cleared.copy(i, j, list);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getSessions() {
                return this.sessions;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final long getFreed() {
                return this.freed;
            }

            public final List<String> component3() {
                return this.failedPaths;
            }

            public final Cleared copy(int sessions, long freed, List<String> failedPaths) {
                Intrinsics.checkNotNullParameter(failedPaths, "failedPaths");
                return new Cleared(sessions, freed, failedPaths);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Cleared)) {
                    return false;
                }
                Cleared cleared = (Cleared) other;
                return this.sessions == cleared.sessions && this.freed == cleared.freed && Intrinsics.areEqual(this.failedPaths, cleared.failedPaths);
            }

            public int hashCode() {
                return (((Integer.hashCode(this.sessions) * 31) + Long.hashCode(this.freed)) * 31) + this.failedPaths.hashCode();
            }

            public String toString() {
                return "Cleared(sessions=" + this.sessions + ", freed=" + this.freed + ", failedPaths=" + this.failedPaths + ")";
            }

            public Cleared(int sessions, long freed, List<String> failedPaths) {
                Intrinsics.checkNotNullParameter(failedPaths, "failedPaths");
                this.sessions = sessions;
                this.freed = freed;
                this.failedPaths = failedPaths;
            }

            public final List<String> getFailedPaths() {
                return this.failedPaths;
            }

            public final long getFreed() {
                return this.freed;
            }

            public final int getSessions() {
                return this.sessions;
            }
        }

        /* JADX INFO: compiled from: StorageUsageViewModel.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/ui/settings/StorageUsageViewModel$BatchResult$Deleted;", "Lcom/openminis/app/ui/settings/StorageUsageViewModel$BatchResult;", Routes.SESSION_LIST, "", "freed", "", "<init>", "(IJ)V", "getSessions", "()I", "getFreed", "()J", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Deleted implements BatchResult {
            public static final int $stable = 0;
            private final long freed;
            private final int sessions;

            public static /* synthetic */ Deleted copy$default(Deleted deleted, int i, long j, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = deleted.sessions;
                }
                if ((i2 & 2) != 0) {
                    j = deleted.freed;
                }
                return deleted.copy(i, j);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getSessions() {
                return this.sessions;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final long getFreed() {
                return this.freed;
            }

            public final Deleted copy(int sessions, long freed) {
                return new Deleted(sessions, freed);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Deleted)) {
                    return false;
                }
                Deleted deleted = (Deleted) other;
                return this.sessions == deleted.sessions && this.freed == deleted.freed;
            }

            public int hashCode() {
                return (Integer.hashCode(this.sessions) * 31) + Long.hashCode(this.freed);
            }

            public String toString() {
                return "Deleted(sessions=" + this.sessions + ", freed=" + this.freed + ")";
            }

            public Deleted(int sessions, long freed) {
                this.sessions = sessions;
                this.freed = freed;
            }

            public final long getFreed() {
                return this.freed;
            }

            public final int getSessions() {
                return this.sessions;
            }
        }
    }

    public final StateFlow<UiState> getState() {
        return this.state;
    }

    public final StateFlow<OrphanedSessionFiles.Result> getOrphanResult() {
        return this.orphanResult;
    }

    public final StateFlow<BatchResult> getResult() {
        return this.result;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.StorageUsageViewModel$scanAll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StorageUsageViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.settings.StorageUsageViewModel$scanAll$1", f = "StorageUsageViewModel.kt", i = {0}, l = {182}, m = "invokeSuspend", n = {"started"}, s = {"J$0"})
    static final class C19781 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        long J$0;
        int label;

        C19781(Continuation<? super C19781> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StorageUsageViewModel.this.new C19781(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19781) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            long started;
            Object $result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    started = System.currentTimeMillis();
                    this.J$0 = started;
                    this.label = 1;
                    Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new StorageUsageViewModel$scanAll$1$scanned$1(StorageUsageViewModel.this, null), this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objWithContext;
                    break;
                    break;
                case 1:
                    $result = obj;
                    long started2 = this.J$0;
                    ResultKt.throwOnFailure($result);
                    started = started2;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            UiState scanned = (UiState) $result;
            MutableStateFlow $this$update$iv = StorageUsageViewModel.this._state;
            while (true) {
                Object prevValue$iv = $this$update$iv.getValue();
                UiState it = (UiState) prevValue$iv;
                MutableStateFlow $this$update$iv2 = $this$update$iv;
                if ($this$update$iv2.compareAndSet(prevValue$iv, UiState.copy$default(scanned, false, 0L, 0L, 0L, null, false, 0L, false, it.getSelecting(), it.getSelectedIds(), false, 1279, null))) {
                    AppLogger.INSTANCE.info(StorageUsageViewModel.TAG, "full scan: " + scanned.getRows().size() + " sessions in " + (System.currentTimeMillis() - started) + "ms");
                    return Unit.INSTANCE;
                }
                $this$update$iv = $this$update$iv2;
            }
        }
    }

    private final void scanAll() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C19781(null), 3, null);
    }

    public final void onListShown() {
        if (this.shellStale) {
            this.shellStale = false;
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.StorageUsageViewModel$onListShown$1, reason: invalid class name */
    /* JADX INFO: compiled from: StorageUsageViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.settings.StorageUsageViewModel$onListShown$1", f = "StorageUsageViewModel.kt", i = {}, l = {222}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StorageUsageViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object $result;
            Object prevValue$iv;
            UiState it;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new StorageUsageViewModel$onListShown$1$size$1(StorageUsageViewModel.this, null), this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objWithContext;
                    break;
                    break;
                case 1:
                    $result = obj;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long size = ((Number) $result).longValue();
            MutableStateFlow $this$update$iv = StorageUsageViewModel.this._state;
            do {
                prevValue$iv = $this$update$iv.getValue();
                it = (UiState) prevValue$iv;
            } while (!$this$update$iv.compareAndSet(prevValue$iv, UiState.copy$default(it, false, size, 0L, 0L, null, false, 0L, false, false, null, false, 2045, null)));
            return Unit.INSTANCE;
        }
    }

    public final void onRootfsOpened() {
        this.shellStale = true;
    }

    public final void onSessionMeasured(String sessionId, long minisSize, long mediaSize) {
        UiState value;
        UiState st;
        Object element$iv;
        SessionStorageInfo it;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        MutableStateFlow<UiState> mutableStateFlow = this._state;
        do {
            value = mutableStateFlow.getValue();
            st = value;
            Iterable $this$firstOrNull$iv = st.getRows();
            Iterator it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                } else {
                    element$iv = it2.next();
                    it = (SessionStorageInfo) element$iv;
                }
            } while (!Intrinsics.areEqual(it.getId(), sessionId));
            SessionStorageInfo row = (SessionStorageInfo) element$iv;
            if (row != null && (row.getMinisSize() != minisSize || row.getMediaSize() != mediaSize)) {
                AppLogger.INSTANCE.info(TAG, "incremental: " + StringsKt.take(sessionId, 8) + StringUtils.SPACE + row.getTotalSize() + "B -> " + (minisSize + mediaSize) + "B (detail)");
                st = UiState.copy$default(st, false, 0L, 0L, 0L, SessionStorageRows.INSTANCE.applyMeasurements(st.getRows(), MapsKt.mapOf(TuplesKt.to(sessionId, SessionStorageInfo.copy$default(row, null, null, minisSize, mediaSize, 0, 19, null)))), false, 0L, false, false, null, false, 2031, null);
            }
        } while (!mutableStateFlow.compareAndSet(value, st));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Set<String> sessionsInUse() {
        SessionActivityTracker t = SessionActivityTracker.INSTANCE;
        return SetsKt.plus(SetsKt.plus(SetsKt.plus((Set) t.getActiveSessions().getValue(), (Iterable) t.getPresentSessions().getValue()), (Iterable) t.getScheduledSessions().getValue()), (Iterable) t.getProcessingSessions().getValue());
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.StorageUsageViewModel$scanOrphans$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StorageUsageViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/data/session/OrphanedSessionFiles$Scan;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.settings.StorageUsageViewModel$scanOrphans$2", f = "StorageUsageViewModel.kt", i = {0}, l = {261}, m = "invokeSuspend", n = {"listed"}, s = {"L$0"})
    static final class C19792 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super OrphanedSessionFiles.Scan>, Object> {
        Object L$0;
        int label;

        C19792(Continuation<? super C19792> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StorageUsageViewModel.this.new C19792(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super OrphanedSessionFiles.Scan> continuation) {
            return ((C19792) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Map<String, List<File>> map;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Map<String, List<File>> mapListFolders = StorageUsageViewModel.this.orphans.listFolders();
                    this.L$0 = mapListFolders;
                    this.label = 1;
                    Object objListSessions = StorageUsageViewModel.this.repo.getDao().listSessions(this);
                    if (objListSessions == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    map = mapListFolders;
                    $result = objListSessions;
                    break;
                    break;
                case 1:
                    Map<String, List<File>> map2 = (Map) this.L$0;
                    ResultKt.throwOnFailure($result);
                    map = map2;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Iterable $this$mapTo$iv = (Iterable) $result;
            Collection destination$iv = new HashSet();
            for (Object item$iv : $this$mapTo$iv) {
                ChatSessionEntity it = (ChatSessionEntity) item$iv;
                destination$iv.add(it.getId());
            }
            HashSet ids = (HashSet) destination$iv;
            return StorageUsageViewModel.this.orphans.scan(map, ids, StorageUsageViewModel.this.sessionsInUse(), System.currentTimeMillis());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object scanOrphans(Continuation<? super OrphanedSessionFiles.Scan> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C19792(null), continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.StorageUsageViewModel$previewOrphanCleanup$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StorageUsageViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.settings.StorageUsageViewModel$previewOrphanCleanup$1", f = "StorageUsageViewModel.kt", i = {}, l = {272}, m = "invokeSuspend", n = {}, s = {})
    static final class C19771 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<OrphanedSessionFiles.Scan, Unit> $onResult;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C19771(Function1<? super OrphanedSessionFiles.Scan, Unit> function1, Continuation<? super C19771> continuation) {
            super(2, continuation);
            this.$onResult = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StorageUsageViewModel.this.new C19771(this.$onResult, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19771) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object $result;
            Object prevValue$iv;
            UiState it;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    Object objScanOrphans = StorageUsageViewModel.this.scanOrphans(this);
                    if (objScanOrphans == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objScanOrphans;
                    break;
                    break;
                case 1:
                    $result = obj;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            OrphanedSessionFiles.Scan scan = (OrphanedSessionFiles.Scan) $result;
            MutableStateFlow $this$update$iv = StorageUsageViewModel.this._state;
            do {
                prevValue$iv = $this$update$iv.getValue();
                it = (UiState) prevValue$iv;
            } while (!$this$update$iv.compareAndSet(prevValue$iv, UiState.copy$default(it, false, 0L, 0L, 0L, null, false, scan.getTotalBytes(), false, false, null, false, 1983, null)));
            this.$onResult.invoke(scan);
            return Unit.INSTANCE;
        }
    }

    public final void previewOrphanCleanup(Function1<? super OrphanedSessionFiles.Scan, Unit> onResult) {
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C19771(onResult, null), 3, null);
    }

    public final void cleanOrphans() {
        UiState value;
        UiState it;
        if (this._state.getValue().isCleaningOrphans()) {
            return;
        }
        MutableStateFlow<UiState> mutableStateFlow = this._state;
        do {
            value = mutableStateFlow.getValue();
            it = value;
        } while (!mutableStateFlow.compareAndSet(value, UiState.copy$default(it, false, 0L, 0L, 0L, null, false, 0L, true, false, null, false, 1919, null)));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass2(null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.StorageUsageViewModel$cleanOrphans$2, reason: invalid class name */
    /* JADX INFO: compiled from: StorageUsageViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.settings.StorageUsageViewModel$cleanOrphans$2", f = "StorageUsageViewModel.kt", i = {}, l = {283}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StorageUsageViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object $result;
            Object prevValue$iv;
            UiState it;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new StorageUsageViewModel$cleanOrphans$2$result$1(StorageUsageViewModel.this, null), this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objWithContext;
                    break;
                    break;
                case 1:
                    $result = obj;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            OrphanedSessionFiles.Result result = (OrphanedSessionFiles.Result) $result;
            AppLogger.INSTANCE.info(StorageUsageViewModel.TAG, "[OrphanCleanup] removed=" + result.getRemovedCount() + " freed=" + result.getFreedBytes() + " kept=" + result.getKeptBytes() + " failed=" + result.getFailedPaths().size());
            MutableStateFlow $this$update$iv = StorageUsageViewModel.this._state;
            do {
                prevValue$iv = $this$update$iv.getValue();
                it = (UiState) prevValue$iv;
            } while (!$this$update$iv.compareAndSet(prevValue$iv, UiState.copy$default(it, false, 0L, 0L, 0L, null, false, RangesKt.coerceAtLeast(it.getOrphanBytes() - result.getFreedBytes(), 0L), false, false, null, false, 1855, null)));
            StorageUsageViewModel.this._orphanResult.setValue(result);
            return Unit.INSTANCE;
        }
    }

    public final void consumeOrphanResult() {
        this._orphanResult.setValue(null);
    }

    public final void clearLogsAndCaches() {
        UiState value;
        UiState it;
        if (this._state.getValue().isClearingLogs()) {
            return;
        }
        MutableStateFlow<UiState> mutableStateFlow = this._state;
        do {
            value = mutableStateFlow.getValue();
            it = value;
        } while (!mutableStateFlow.compareAndSet(value, UiState.copy$default(it, false, 0L, 0L, 0L, null, true, 0L, false, false, null, false, 2015, null)));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C19742(null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.StorageUsageViewModel$clearLogsAndCaches$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StorageUsageViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.settings.StorageUsageViewModel$clearLogsAndCaches$2", f = "StorageUsageViewModel.kt", i = {}, l = {304}, m = "invokeSuspend", n = {}, s = {})
    static final class C19742 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C19742(Continuation<? super C19742> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StorageUsageViewModel.this.new C19742(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19742) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object $result;
            Object prevValue$iv;
            UiState it;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new StorageUsageViewModel$clearLogsAndCaches$2$size$1(StorageUsageViewModel.this, null), this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objWithContext;
                    break;
                    break;
                case 1:
                    $result = obj;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long size = ((Number) $result).longValue();
            MutableStateFlow $this$update$iv = StorageUsageViewModel.this._state;
            do {
                prevValue$iv = $this$update$iv.getValue();
                it = (UiState) prevValue$iv;
            } while (!$this$update$iv.compareAndSet(prevValue$iv, UiState.copy$default(it, false, 0L, 0L, size, null, false, 0L, false, false, null, false, 2007, null)));
            return Unit.INSTANCE;
        }
    }

    public static /* synthetic */ void startSelecting$default(StorageUsageViewModel storageUsageViewModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        storageUsageViewModel.startSelecting(str);
    }

    public final void startSelecting(String initial) {
        UiState value;
        UiState it;
        MutableStateFlow<UiState> mutableStateFlow = this._state;
        do {
            value = mutableStateFlow.getValue();
            it = value;
        } while (!mutableStateFlow.compareAndSet(value, UiState.copy$default(it, false, 0L, 0L, 0L, null, false, 0L, false, true, SetsKt.setOfNotNull(initial), false, 1279, null)));
    }

    public final void stopSelecting() {
        UiState value;
        UiState it;
        MutableStateFlow<UiState> mutableStateFlow = this._state;
        do {
            value = mutableStateFlow.getValue();
            it = value;
        } while (!mutableStateFlow.compareAndSet(value, UiState.copy$default(it, false, 0L, 0L, 0L, null, false, 0L, false, false, SetsKt.emptySet(), false, 1279, null)));
    }

    public final void toggle(String id) {
        UiState value;
        UiState st;
        Intrinsics.checkNotNullParameter(id, "id");
        MutableStateFlow<UiState> mutableStateFlow = this._state;
        do {
            value = mutableStateFlow.getValue();
            st = value;
        } while (!mutableStateFlow.compareAndSet(value, UiState.copy$default(st, false, 0L, 0L, 0L, null, false, 0L, false, false, st.getSelectedIds().contains(id) ? SetsKt.minus(st.getSelectedIds(), id) : SetsKt.plus(st.getSelectedIds(), id), false, 1535, null)));
    }

    public final void toggleSelectAll() {
        UiState value;
        UiState st;
        Set all;
        MutableStateFlow<UiState> mutableStateFlow = this._state;
        do {
            value = mutableStateFlow.getValue();
            st = value;
            Iterable $this$map$iv = st.getRows();
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                SessionStorageInfo it = (SessionStorageInfo) item$iv$iv;
                destination$iv$iv.add(it.getId());
            }
            all = CollectionsKt.toSet((List) destination$iv$iv);
        } while (!mutableStateFlow.compareAndSet(value, UiState.copy$default(st, false, 0L, 0L, 0L, null, false, 0L, false, false, st.getSelectedIds().containsAll(all) ? SetsKt.emptySet() : all, false, 1535, null)));
    }

    public final void clearSelectedFiles() {
        UiState value;
        UiState it;
        List ids = CollectionsKt.toList(this._state.getValue().getSelectedIds());
        if (ids.isEmpty() || this._state.getValue().getBatchBusy()) {
            return;
        }
        MutableStateFlow<UiState> mutableStateFlow = this._state;
        do {
            value = mutableStateFlow.getValue();
            it = value;
        } while (!mutableStateFlow.compareAndSet(value, UiState.copy$default(it, false, 0L, 0L, 0L, null, false, 0L, false, false, null, true, 1023, null)));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C19752(ids, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.StorageUsageViewModel$clearSelectedFiles$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StorageUsageViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.settings.StorageUsageViewModel$clearSelectedFiles$2", f = "StorageUsageViewModel.kt", i = {0}, l = {342}, m = "invokeSuspend", n = {"before"}, s = {"J$0"})
    static final class C19752 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<String> $ids;
        long J$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19752(List<String> list, Continuation<? super C19752> continuation) {
            super(2, continuation);
            this.$ids = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StorageUsageViewModel.this.new C19752(this.$ids, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19752) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            long before;
            Object $result;
            Object prevValue$iv;
            UiState it;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Iterable $this$filterTo$iv$iv = ((UiState) StorageUsageViewModel.this._state.getValue()).getRows();
                    List<String> list = this.$ids;
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filterTo$iv$iv) {
                        SessionStorageInfo it2 = (SessionStorageInfo) element$iv$iv;
                        if (list.contains(it2.getId())) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    long totalSize = 0;
                    for (SessionStorageInfo it3 : (List) destination$iv$iv) {
                        totalSize += it3.getTotalSize();
                    }
                    before = totalSize;
                    this.J$0 = before;
                    this.label = 1;
                    Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(StorageUsageViewModel.this, this.$ids, null), this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objWithContext;
                    break;
                    break;
                case 1:
                    $result = obj;
                    before = this.J$0;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Pair pair = (Pair) $result;
            List failed = (List) pair.component1();
            Map<String, SessionStorageInfo> map = (Map) pair.component2();
            long totalSize2 = 0;
            for (SessionStorageInfo it4 : map.values()) {
                totalSize2 += it4 != null ? it4.getTotalSize() : 0L;
            }
            long after = totalSize2;
            MutableStateFlow $this$update$iv = StorageUsageViewModel.this._state;
            do {
                prevValue$iv = $this$update$iv.getValue();
                it = (UiState) prevValue$iv;
            } while (!$this$update$iv.compareAndSet(prevValue$iv, UiState.copy$default(it, false, 0L, 0L, 0L, SessionStorageRows.INSTANCE.applyMeasurements(it.getRows(), map), false, 0L, false, false, SetsKt.emptySet(), false, 239, null)));
            AppLogger.INSTANCE.info(StorageUsageViewModel.TAG, "incremental: cleared " + this.$ids.size() + " sessions, " + (before - after) + "B freed, " + failed.size() + " failed");
            StorageUsageViewModel.this._result.setValue(new BatchResult.Cleared(this.$ids.size(), RangesKt.coerceAtLeast(before - after, 0L), failed));
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.settings.StorageUsageViewModel$clearSelectedFiles$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: StorageUsageViewModel.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0001*\u00020\u0006H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "", "", "Lcom/openminis/app/ui/settings/SessionStorageInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.ui.settings.StorageUsageViewModel$clearSelectedFiles$2$1", f = "StorageUsageViewModel.kt", i = {}, l = {343}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends List<? extends String>, ? extends Map<String, ? extends SessionStorageInfo>>>, Object> {
            final /* synthetic */ List<String> $ids;
            int label;
            final /* synthetic */ StorageUsageViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(StorageUsageViewModel storageUsageViewModel, List<String> list, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = storageUsageViewModel;
                this.$ids = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$ids, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends List<? extends String>, ? extends Map<String, ? extends SessionStorageInfo>>> continuation) {
                return invoke2(coroutineScope, (Continuation<? super Pair<? extends List<String>, ? extends Map<String, SessionStorageInfo>>>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<? extends List<String>, ? extends Map<String, SessionStorageInfo>>> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object $result;
                Object $result2;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        $result = obj;
                        this.label = 1;
                        Object objListSessions = this.this$0.repo.getDao().listSessions(this);
                        if (objListSessions == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result2 = objListSessions;
                        break;
                        break;
                    case 1:
                        $result2 = obj;
                        ResultKt.throwOnFailure($result2);
                        $result = $result2;
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                List<ChatSessionEntity> list = (List) $result2;
                List<ChatSessionEntity> $this$associate$iv = list;
                int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
                Map destination$iv$iv = new LinkedHashMap(capacity$iv);
                for (Object element$iv$iv : $this$associate$iv) {
                    ChatSessionEntity it = (ChatSessionEntity) element$iv$iv;
                    Pair pair = TuplesKt.to(it.getId(), it.getParentSessionId());
                    destination$iv$iv.put(pair.getFirst(), pair.getSecond());
                }
                Iterable $this$flatMapTo$iv$iv = this.$ids;
                StorageUsageViewModel storageUsageViewModel = this.this$0;
                Collection destination$iv$iv2 = new ArrayList();
                for (Object element$iv$iv2 : $this$flatMapTo$iv$iv) {
                    String root = (String) element$iv$iv2;
                    List<String> listMembersOf = SessionTree.INSTANCE.membersOf(root, destination$iv$iv);
                    if (listMembersOf.isEmpty()) {
                        listMembersOf = CollectionsKt.listOf(root);
                    }
                    Iterable $this$flatMapTo$iv$iv2 = listMembersOf;
                    Collection destination$iv$iv3 = new ArrayList();
                    for (Object element$iv$iv3 : $this$flatMapTo$iv$iv2) {
                        Object $result3 = $result;
                        Iterable list$iv$iv = storageUsageViewModel.storage.deleteFilesDetailed((String) element$iv$iv3).getFailedPaths();
                        CollectionsKt.addAll(destination$iv$iv3, list$iv$iv);
                        $result = $result3;
                    }
                    Object $result4 = $result;
                    Iterable list$iv$iv2 = (List) destination$iv$iv3;
                    CollectionsKt.addAll(destination$iv$iv2, list$iv$iv2);
                    $result = $result4;
                }
                List failed = (List) destination$iv$iv2;
                return TuplesKt.to(failed, SessionStorageRows.INSTANCE.measureRoots(this.$ids, list, this.this$0.storage));
            }
        }
    }

    public final void deleteSelected() {
        UiState value;
        UiState it;
        List ids = CollectionsKt.toList(this._state.getValue().getSelectedIds());
        if (ids.isEmpty() || this._state.getValue().getBatchBusy()) {
            return;
        }
        MutableStateFlow<UiState> mutableStateFlow = this._state;
        do {
            value = mutableStateFlow.getValue();
            it = value;
        } while (!mutableStateFlow.compareAndSet(value, UiState.copy$default(it, false, 0L, 0L, 0L, null, false, 0L, false, false, null, true, 1023, null)));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C19762(ids, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.StorageUsageViewModel$deleteSelected$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StorageUsageViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.settings.StorageUsageViewModel$deleteSelected$2", f = "StorageUsageViewModel.kt", i = {0}, l = {374}, m = "invokeSuspend", n = {"before"}, s = {"J$0"})
    static final class C19762 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<String> $ids;
        long J$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19762(List<String> list, Continuation<? super C19762> continuation) {
            super(2, continuation);
            this.$ids = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StorageUsageViewModel.this.new C19762(this.$ids, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19762) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            long before;
            Object $result;
            Object prevValue$iv;
            UiState it;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Iterable $this$filterTo$iv$iv = ((UiState) StorageUsageViewModel.this._state.getValue()).getRows();
                    List<String> list = this.$ids;
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filterTo$iv$iv) {
                        SessionStorageInfo it2 = (SessionStorageInfo) element$iv$iv;
                        if (list.contains(it2.getId())) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    long totalSize = 0;
                    for (SessionStorageInfo it3 : (List) destination$iv$iv) {
                        totalSize += it3.getTotalSize();
                    }
                    before = totalSize;
                    this.J$0 = before;
                    this.label = 1;
                    Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$ids, StorageUsageViewModel.this, null), this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objWithContext;
                    break;
                    break;
                case 1:
                    $result = obj;
                    before = this.J$0;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Pair pair = (Pair) $result;
            Map<String, SessionStorageInfo> map = (Map) pair.component1();
            long db = ((Number) pair.component2()).longValue();
            long totalSize2 = 0;
            for (SessionStorageInfo it4 : map.values()) {
                totalSize2 += it4 != null ? it4.getTotalSize() : 0L;
            }
            long remaining = totalSize2;
            Iterable $this$count$iv = map.values();
            int i = 0;
            if (!($this$count$iv instanceof Collection) || !((Collection) $this$count$iv).isEmpty()) {
                int count$iv = 0;
                for (Object element$iv : $this$count$iv) {
                    SessionStorageInfo it5 = (SessionStorageInfo) element$iv;
                    if ((it5 == null) && (count$iv = count$iv + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
                i = count$iv;
            }
            int deleted = i;
            MutableStateFlow $this$update$iv = StorageUsageViewModel.this._state;
            do {
                prevValue$iv = $this$update$iv.getValue();
                it = (UiState) prevValue$iv;
            } while (!$this$update$iv.compareAndSet(prevValue$iv, UiState.copy$default(it, false, 0L, db, 0L, SessionStorageRows.INSTANCE.applyMeasurements(it.getRows(), map), false, 0L, false, false, SetsKt.emptySet(), false, 235, null)));
            AppLogger.INSTANCE.info(StorageUsageViewModel.TAG, "incremental: deleted " + deleted + "/" + this.$ids.size() + " sessions, " + (before - remaining) + "B freed");
            StorageUsageViewModel.this._result.setValue(new BatchResult.Deleted(deleted, RangesKt.coerceAtLeast(before - remaining, 0L)));
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.settings.StorageUsageViewModel$deleteSelected$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: StorageUsageViewModel.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u001c\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002\u0012\u0004\u0012\u00020\u00050\u0001*\u00020\u0006H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "", "Lcom/openminis/app/ui/settings/SessionStorageInfo;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.ui.settings.StorageUsageViewModel$deleteSelected$2$1", f = "StorageUsageViewModel.kt", i = {}, l = {375, 378}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Map<String, ? extends SessionStorageInfo>, ? extends Long>>, Object> {
            final /* synthetic */ List<String> $ids;
            Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ StorageUsageViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(List<String> list, StorageUsageViewModel storageUsageViewModel, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$ids = list;
                this.this$0 = storageUsageViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$ids, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Map<String, ? extends SessionStorageInfo>, ? extends Long>> continuation) {
                return invoke2(coroutineScope, (Continuation<? super Pair<? extends Map<String, SessionStorageInfo>, Long>>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Map<String, SessionStorageInfo>, Long>> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x004c  */
            /* JADX WARN: Code duplicated, block: B:13:0x0072 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:14:0x0073  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0073 -> B:15:0x0077). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                /*
                    Method dump skipped, instruction units count: 204
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.settings.StorageUsageViewModel.C19762.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }
    }

    public final void consumeResult() {
        this._result.setValue(null);
    }

    /* JADX INFO: compiled from: StorageUsageViewModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/openminis/app/ui/settings/StorageUsageViewModel$Companion;", "", "<init>", "()V", "TAG", "", "factory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "context", "Landroid/content/Context;", "repo", "Lcom/openminis/app/data/repository/ChatRepository;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ViewModelProvider.Factory factory(final Context context, final ChatRepository repo) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(repo, "repo");
            return new ViewModelProvider.Factory() { // from class: com.openminis.app.ui.settings.StorageUsageViewModel$Companion$factory$1
                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public <T extends ViewModel> T create(Class<T> modelClass) {
                    Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    return new StorageUsageViewModel(applicationContext, repo);
                }
            };
        }
    }
}
