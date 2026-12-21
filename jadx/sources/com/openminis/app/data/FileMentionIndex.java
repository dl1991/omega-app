package com.openminis.app.data;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: FileMentionIndex.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes24.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 H2\u00020\u0001:\u0004EFGHB9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rB\u0011\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\f\u0010\u0010J\u000e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001cJ\u000e\u0010%\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001cJ\u001e\u0010&\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020\u001fH\u0082@¢\u0006\u0002\u0010(JD\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00130\u00062\u0006\u0010$\u001a\u00020\u001c2\u0018\u0010*\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020,0+0\u00062\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u001c0.H\u0002J@\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00130\u00062\u0006\u00100\u001a\u00020\u00032\u0006\u00101\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020,2\b\u00102\u001a\u0004\u0018\u00010\u001c2\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u000204H\u0002J$\u00106\u001a\u00020#2\u0006\u0010'\u001a\u00020\u001f2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00130\u0006H\u0082@¢\u0006\u0002\u00108J\u001e\u00109\u001a\b\u0012\u0004\u0012\u00020\u00130\u00062\u0006\u0010:\u001a\u00020\u001c2\b\b\u0002\u0010;\u001a\u000204J\u0018\u0010<\u001a\u00020\u00192\u0006\u0010=\u001a\u00020\u001c2\u0006\u0010:\u001a\u00020\u001cH\u0002J\u0018\u0010>\u001a\u00020\u00192\u0006\u0010?\u001a\u00020\u001c2\u0006\u0010:\u001a\u00020\u001cH\u0002J\u0010\u0010@\u001a\u00020\u00192\u0006\u0010A\u001a\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00060\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00060\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010B\u001a\u0012\u0012\u0004\u0012\u00020\u00130Cj\b\u0012\u0004\u0012\u00020\u0013`DX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/openminis/app/data/FileMentionIndex;", "", "filesDir", "Ljava/io/File;", "mountsProvider", "Lkotlin/Function0;", "", "Lcom/openminis/app/data/FileMentionIndex$MountEntry;", "cacheTtlMs", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Ljava/io/File;Lkotlin/jvm/functions/Function0;JLkotlinx/coroutines/CoroutineScope;)V", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "_entries", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/openminis/app/data/FileMentionIndex$Entry;", "entries", "Lkotlinx/coroutines/flow/StateFlow;", "getEntries", "()Lkotlinx/coroutines/flow/StateFlow;", "_isScanning", "", "isScanning", "lastScanSessionId", "", "lastScanAt", "currentScanToken", "Ljava/util/UUID;", "currentJob", "Lkotlinx/coroutines/Job;", "refreshIfNeeded", "", "sessionId", "refresh", "scan", "token", "(Ljava/lang/String;Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "layerEntries", "layers", "Lkotlin/Pair;", "Lcom/openminis/app/data/FileMentionIndex$Scope;", "linuxRootFor", "Lkotlin/Function1;", "scanDir", "root", "linuxRoot", "mountName", "maxDepth", "", "budget", "publish", "collected", "(Ljava/util/UUID;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "matches", "query", "limit", "basenameWordBoundaryContains", "base", "anyPathComponentMatches", "path", "isTopLevelScopeRoot", "entry", "defaultOrdering", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "Scope", "MountEntry", "Entry", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = DeviceIdentity.CUSTOM_NAME_MAX_LENGTH)
public final class FileMentionIndex {
    public static final long DEFAULT_CACHE_TTL_MS = 600000;
    public static final int DEFAULT_MATCH_LIMIT = 100;
    public static final int GLOBAL_SCAN_BUDGET = 5000;
    public static final int MOUNT_SCAN_MAX_DEPTH = 3;
    private final MutableStateFlow<List<Entry>> _entries;
    private final MutableStateFlow<Boolean> _isScanning;
    private final long cacheTtlMs;
    private Job currentJob;
    private UUID currentScanToken;
    private final Comparator<Entry> defaultOrdering;
    private final StateFlow<List<Entry>> entries;
    private final File filesDir;
    private final StateFlow<Boolean> isScanning;
    private long lastScanAt;
    private String lastScanSessionId;
    private final Function0<List<MountEntry>> mountsProvider;
    private final CoroutineScope scope;
    public static final int $stable = 8;
    private static final Set<String> SKIP_DIR_NAMES = SetsKt.setOf(new String[]{".git", ".svn", ".hg", "node_modules", ".venv", "venv", "__pycache__", ".build", ".gradle", ".idea", ".tox", ".mypy_cache", ".pytest_cache", ".ruff_cache"});

    /* JADX INFO: renamed from: com.openminis.app.data.FileMentionIndex$scan$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FileMentionIndex.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DeviceIdentity.CUSTOM_NAME_MAX_LENGTH)
    @DebugMetadata(c = "com.openminis.app.data.FileMentionIndex", f = "FileMentionIndex.kt", i = {0, 0, 0, 0, 1, 1, 1, 2, 2, 2, 2}, l = {129, 143, 176}, m = "scan", n = {"this", "sessionId", "token", "collected", "this", "token", "collected", "this", "token", "collected", "budget"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "I$0"})
    static final class C00011 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C00011(Continuation<? super C00011> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FileMentionIndex.this.scan(null, null, (Continuation) this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FileMentionIndex(File filesDir, Function0<? extends List<MountEntry>> function0, long cacheTtlMs, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(filesDir, "filesDir");
        Intrinsics.checkNotNullParameter(function0, "mountsProvider");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.filesDir = filesDir;
        this.mountsProvider = function0;
        this.cacheTtlMs = cacheTtlMs;
        this.scope = scope;
        this._entries = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.entries = FlowKt.asStateFlow(this._entries);
        this._isScanning = StateFlowKt.MutableStateFlow(false);
        this.isScanning = FlowKt.asStateFlow(this._isScanning);
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
        this.currentScanToken = uuidRandomUUID;
        final Comparator comparator = new Comparator() { // from class: com.openminis.app.data.FileMentionIndex$special$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                FileMentionIndex.Entry it = (FileMentionIndex.Entry) t;
                Integer numValueOf = Integer.valueOf(it.getScope().getOrder());
                FileMentionIndex.Entry it2 = (FileMentionIndex.Entry) t2;
                return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(it2.getScope().getOrder()));
            }
        };
        final Comparator comparator2 = new Comparator() { // from class: com.openminis.app.data.FileMentionIndex$special$$inlined$thenByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                FileMentionIndex.Entry it = (FileMentionIndex.Entry) t2;
                Boolean boolValueOf = Boolean.valueOf(this.isTopLevelScopeRoot(it));
                FileMentionIndex.Entry it2 = (FileMentionIndex.Entry) t;
                return ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(this.isTopLevelScopeRoot(it2)));
            }
        };
        final Comparator comparator3 = new Comparator() { // from class: com.openminis.app.data.FileMentionIndex$special$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator2.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                FileMentionIndex.Entry it = (FileMentionIndex.Entry) t;
                Boolean boolValueOf = Boolean.valueOf(it.isDirectory());
                FileMentionIndex.Entry it2 = (FileMentionIndex.Entry) t2;
                return ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(it2.isDirectory()));
            }
        };
        this.defaultOrdering = new Comparator() { // from class: com.openminis.app.data.FileMentionIndex$special$$inlined$thenByDescending$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator3.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                FileMentionIndex.Entry it = (FileMentionIndex.Entry) t2;
                Long lValueOf = Long.valueOf(it.getModifiedAt());
                FileMentionIndex.Entry it2 = (FileMentionIndex.Entry) t;
                return ComparisonsKt.compareValues(lValueOf, Long.valueOf(it2.getModifiedAt()));
            }
        };
    }

    public /* synthetic */ FileMentionIndex(File file, Function0 function0, long j, CoroutineScope coroutineScope, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i & 2) != 0 ? new Function0() { // from class: com.openminis.app.data.FileMentionIndex$$ExternalSyntheticLambda0
            public final Object invoke() {
                return CollectionsKt.emptyList();
            }
        } : function0, (i & 4) != 0 ? 600000L : j, (i & 8) != 0 ? CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO())) : coroutineScope);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FileMentionIndex(Context context) {
        this(new File(context.getFilesDir(), "minis-global"), null, 0L, null, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: compiled from: FileMentionIndex.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/data/FileMentionIndex$Scope;", "", "displayLabel", "", "order", "", "rankBoost", "<init>", "(Ljava/lang/String;ILjava/lang/String;II)V", "getDisplayLabel", "()Ljava/lang/String;", "getOrder", "()I", "getRankBoost", "SKILLS", "ATTACHMENTS", "MOUNT", "SHARED", "WORKSPACE", "MEMORY", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = DeviceIdentity.CUSTOM_NAME_MAX_LENGTH)
    public enum Scope {
        SKILLS("skills", 0, 600),
        ATTACHMENTS("attachments", 1, 500),
        MOUNT("mount", 2, 400),
        SHARED("shared", 3, 300),
        WORKSPACE("workspace", 4, 200),
        MEMORY("memory", 5, 100);

        private final String displayLabel;
        private final int order;
        private final int rankBoost;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        Scope(String displayLabel, int order, int rankBoost) {
            this.displayLabel = displayLabel;
            this.order = order;
            this.rankBoost = rankBoost;
        }

        public final String getDisplayLabel() {
            return this.displayLabel;
        }

        public final int getOrder() {
            return this.order;
        }

        public final int getRankBoost() {
            return this.rankBoost;
        }

        public static EnumEntries<Scope> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: FileMentionIndex.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/data/FileMentionIndex$MountEntry;", "", "name", "", "root", "Ljava/io/File;", "<init>", "(Ljava/lang/String;Ljava/io/File;)V", "getName", "()Ljava/lang/String;", "getRoot", "()Ljava/io/File;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = DeviceIdentity.CUSTOM_NAME_MAX_LENGTH)
    public static final /* data */ class MountEntry {
        public static final int $stable = 8;
        private final String name;
        private final File root;

        public static /* synthetic */ MountEntry copy$default(MountEntry mountEntry, String str, File file, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mountEntry.name;
            }
            if ((i & 2) != 0) {
                file = mountEntry.root;
            }
            return mountEntry.copy(str, file);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final File getRoot() {
            return this.root;
        }

        public final MountEntry copy(String name, File root) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(root, "root");
            return new MountEntry(name, root);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MountEntry)) {
                return false;
            }
            MountEntry mountEntry = (MountEntry) other;
            return Intrinsics.areEqual(this.name, mountEntry.name) && Intrinsics.areEqual(this.root, mountEntry.root);
        }

        public int hashCode() {
            return (this.name.hashCode() * 31) + this.root.hashCode();
        }

        public String toString() {
            return "MountEntry(name=" + this.name + ", root=" + this.root + ")";
        }

        public MountEntry(String name, File root) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(root, "root");
            this.name = name;
            this.root = root;
        }

        public final String getName() {
            return this.name;
        }

        public final File getRoot() {
            return this.root;
        }
    }

    /* JADX INFO: compiled from: FileMentionIndex.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J=\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000eR\u0011\u0010\u0017\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000e¨\u0006$"}, d2 = {"Lcom/openminis/app/data/FileMentionIndex$Entry;", "", "linuxPath", "", "scope", "Lcom/openminis/app/data/FileMentionIndex$Scope;", "mountName", "modifiedAt", "", "isDirectory", "", "<init>", "(Ljava/lang/String;Lcom/openminis/app/data/FileMentionIndex$Scope;Ljava/lang/String;JZ)V", "getLinuxPath", "()Ljava/lang/String;", "getScope", "()Lcom/openminis/app/data/FileMentionIndex$Scope;", "getMountName", "getModifiedAt", "()J", "()Z", "basename", "getBasename", "displayPath", "getDisplayPath", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = DeviceIdentity.CUSTOM_NAME_MAX_LENGTH)
    public static final /* data */ class Entry {
        public static final int $stable = 0;
        private final boolean isDirectory;
        private final String linuxPath;
        private final long modifiedAt;
        private final String mountName;
        private final Scope scope;

        public static /* synthetic */ Entry copy$default(Entry entry, String str, Scope scope, String str2, long j, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = entry.linuxPath;
            }
            if ((i & 2) != 0) {
                scope = entry.scope;
            }
            Scope scope2 = scope;
            if ((i & 4) != 0) {
                str2 = entry.mountName;
            }
            String str3 = str2;
            if ((i & 8) != 0) {
                j = entry.modifiedAt;
            }
            long j2 = j;
            if ((i & 16) != 0) {
                z = entry.isDirectory;
            }
            return entry.copy(str, scope2, str3, j2, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLinuxPath() {
            return this.linuxPath;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Scope getScope() {
            return this.scope;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getMountName() {
            return this.mountName;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getModifiedAt() {
            return this.modifiedAt;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getIsDirectory() {
            return this.isDirectory;
        }

        public final Entry copy(String linuxPath, Scope scope, String mountName, long modifiedAt, boolean isDirectory) {
            Intrinsics.checkNotNullParameter(linuxPath, "linuxPath");
            Intrinsics.checkNotNullParameter(scope, "scope");
            return new Entry(linuxPath, scope, mountName, modifiedAt, isDirectory);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return Intrinsics.areEqual(this.linuxPath, entry.linuxPath) && this.scope == entry.scope && Intrinsics.areEqual(this.mountName, entry.mountName) && this.modifiedAt == entry.modifiedAt && this.isDirectory == entry.isDirectory;
        }

        public int hashCode() {
            return (((((((this.linuxPath.hashCode() * 31) + this.scope.hashCode()) * 31) + (this.mountName == null ? 0 : this.mountName.hashCode())) * 31) + Long.hashCode(this.modifiedAt)) * 31) + Boolean.hashCode(this.isDirectory);
        }

        public String toString() {
            return "Entry(linuxPath=" + this.linuxPath + ", scope=" + this.scope + ", mountName=" + this.mountName + ", modifiedAt=" + this.modifiedAt + ", isDirectory=" + this.isDirectory + ")";
        }

        public Entry(String linuxPath, Scope scope, String mountName, long modifiedAt, boolean isDirectory) {
            Intrinsics.checkNotNullParameter(linuxPath, "linuxPath");
            Intrinsics.checkNotNullParameter(scope, "scope");
            this.linuxPath = linuxPath;
            this.scope = scope;
            this.mountName = mountName;
            this.modifiedAt = modifiedAt;
            this.isDirectory = isDirectory;
        }

        public final String getLinuxPath() {
            return this.linuxPath;
        }

        public final Scope getScope() {
            return this.scope;
        }

        public final String getMountName() {
            return this.mountName;
        }

        public final long getModifiedAt() {
            return this.modifiedAt;
        }

        public final boolean isDirectory() {
            return this.isDirectory;
        }

        public final String getBasename() {
            String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(this.linuxPath, '/', (String) null, 2, (Object) null);
            if (strSubstringAfterLast$default.length() == 0) {
                strSubstringAfterLast$default = this.linuxPath;
            }
            return strSubstringAfterLast$default;
        }

        public final String getDisplayPath() {
            return StringsKt.removePrefix(this.linuxPath, "/var/minis/");
        }
    }

    public final StateFlow<List<Entry>> getEntries() {
        return this.entries;
    }

    public final StateFlow<Boolean> isScanning() {
        return this.isScanning;
    }

    public final void refreshIfNeeded(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        long now = System.currentTimeMillis();
        boolean sameSession = Intrinsics.areEqual(this.lastScanSessionId, sessionId);
        boolean fresh = now - this.lastScanAt < this.cacheTtlMs;
        if (sameSession && fresh && !((Collection) this._entries.getValue()).isEmpty()) {
            return;
        }
        this.lastScanSessionId = sessionId;
        this.lastScanAt = now;
        UUID token = UUID.randomUUID();
        this.currentScanToken = token;
        Job job = this.currentJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.currentJob = BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(sessionId, token, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.openminis.app.data.FileMentionIndex$refreshIfNeeded$1, reason: invalid class name */
    /* JADX INFO: compiled from: FileMentionIndex.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DeviceIdentity.CUSTOM_NAME_MAX_LENGTH)
    @DebugMetadata(c = "com.openminis.app.data.FileMentionIndex$refreshIfNeeded$1", f = "FileMentionIndex.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $sessionId;
        final /* synthetic */ UUID $token;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, UUID uuid, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$sessionId = str;
            this.$token = uuid;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FileMentionIndex.this.new AnonymousClass1(this.$sessionId, this.$token, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    FileMentionIndex fileMentionIndex = FileMentionIndex.this;
                    String str = this.$sessionId;
                    UUID uuid = this.$token;
                    Intrinsics.checkNotNull(uuid);
                    this.label = 1;
                    if (fileMentionIndex.scan(str, uuid, (Continuation) this) == coroutine_suspended) {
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

    public final void refresh(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.lastScanAt = 0L;
        refreshIfNeeded(sessionId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:38:0x019c A[Catch: all -> 0x0248, TRY_LEAVE, TryCatch #2 {all -> 0x0248, blocks: (B:36:0x0196, B:38:0x019c, B:45:0x01ba, B:47:0x01f3), top: B:69:0x0196 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x01ba A[Catch: all -> 0x0248, TRY_ENTER, TryCatch #2 {all -> 0x0248, blocks: (B:36:0x0196, B:38:0x019c, B:45:0x01ba, B:47:0x01f3), top: B:69:0x0196 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x01f3 A[Catch: all -> 0x0248, TRY_LEAVE, TryCatch #2 {all -> 0x0248, blocks: (B:36:0x0196, B:38:0x019c, B:45:0x01ba, B:47:0x01f3), top: B:69:0x0196 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x021d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0231 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x0232  */
    /* JADX WARN: Code duplicated, block: B:67:0x01aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0232 -> B:55:0x0233). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.lang.Object scan(java.lang.String r26, java.util.UUID r27, kotlin.coroutines.Continuation<? super kotlin.Unit> r28) {
        /*
            Method dump skipped, instruction units count: 612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.data.FileMentionIndex.scan(java.lang.String, java.util.UUID, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String scan$lambda$1(String $sessionId, Scope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        return "/var/minis/" + scope.getDisplayLabel() + "/" + $sessionId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String scan$lambda$3(Scope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        return "/var/minis/" + scope.getDisplayLabel();
    }

    private final List<Entry> layerEntries(String sessionId, List<? extends Pair<? extends File, ? extends Scope>> layers, Function1<? super Scope, String> linuxRootFor) {
        List out = new ArrayList();
        for (Pair<? extends File, ? extends Scope> pair : layers) {
            File dir = (File) pair.component1();
            Scope scope = (Scope) pair.component2();
            if (dir.isDirectory()) {
                String linuxRoot = (String) linuxRootFor.invoke(scope);
                out.add(new Entry(linuxRoot, scope, null, dir.lastModified(), true));
                CollectionsKt.addAll(out, scanDir(dir, linuxRoot, scope, null, Integer.MAX_VALUE, GLOBAL_SCAN_BUDGET));
            }
        }
        return out;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [int] */
    /* JADX WARN: Type inference failed for: r11v3 */
    private final List<Entry> scanDir(File root, String linuxRoot, Scope scope, String mountName, int maxDepth, int budget) {
        int i = budget;
        ArrayList arrayList = new ArrayList();
        String absolutePath = root.getAbsolutePath();
        Collection arrayDeque = new ArrayDeque();
        boolean z = false;
        arrayDeque.addLast(TuplesKt.to(root, 0));
        while (!arrayDeque.isEmpty() && arrayList.size() < i) {
            Pair pair = (Pair) arrayDeque.removeFirst();
            File file = (File) pair.component1();
            int iIntValue = ((Number) pair.component2()).intValue();
            if (iIntValue <= maxDepth) {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    int length = fileArrListFiles.length;
                    ?? r11 = z;
                    while (true) {
                        if (r11 >= length) {
                            i = budget;
                            z = false;
                            break;
                        }
                        File file2 = fileArrListFiles[r11];
                        if (arrayList.size() >= i) {
                            i = budget;
                            z = false;
                            break;
                        }
                        String name = file2.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        if (!StringsKt.startsWith$default(name, ".", z, 2, (Object) null) && (!file2.isDirectory() || !SKIP_DIR_NAMES.contains(file2.getName()))) {
                            String absolutePath2 = file2.getAbsolutePath();
                            Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                            Intrinsics.checkNotNull(absolutePath);
                            String strRemovePrefix = StringsKt.removePrefix(StringsKt.removePrefix(absolutePath2, absolutePath), "/");
                            if (!(strRemovePrefix.length() == 0 ? true : z)) {
                                arrayList.add(new Entry(linuxRoot + "/" + strRemovePrefix, scope, mountName, file2.lastModified(), file2.isDirectory()));
                                if (file2.isDirectory() && iIntValue + 1 <= maxDepth) {
                                    arrayDeque.addLast(TuplesKt.to(file2, Integer.valueOf(iIntValue + 1)));
                                }
                            }
                        }
                        i = budget;
                        z = false;
                        r11++;
                    }
                }
            } else {
                i = budget;
                z = false;
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object publish(UUID token, List<Entry> list, Continuation<? super Unit> continuation) {
        if (!Intrinsics.areEqual(this.currentScanToken, token)) {
            return Unit.INSTANCE;
        }
        List<Entry> $this$associateBy$iv = list;
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associateBy$iv) {
            Entry it = (Entry) element$iv$iv;
            destination$iv$iv.put(it.getLinuxPath(), element$iv$iv);
        }
        Collection deduped = destination$iv$iv.values();
        List sorted = CollectionsKt.sortedWith(deduped, this.defaultOrdering);
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(token, sorted, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.data.FileMentionIndex$publish$2, reason: invalid class name */
    /* JADX INFO: compiled from: FileMentionIndex.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DeviceIdentity.CUSTOM_NAME_MAX_LENGTH)
    @DebugMetadata(c = "com.openminis.app.data.FileMentionIndex$publish$2", f = "FileMentionIndex.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<Entry> $sorted;
        final /* synthetic */ UUID $token;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(UUID uuid, List<Entry> list, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$token = uuid;
            this.$sorted = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FileMentionIndex.this.new AnonymousClass2(this.$token, this.$sorted, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (!Intrinsics.areEqual(FileMentionIndex.this.currentScanToken, this.$token)) {
                        return Unit.INSTANCE;
                    }
                    FileMentionIndex.this._entries.setValue(this.$sorted);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public static /* synthetic */ List matches$default(FileMentionIndex fileMentionIndex, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 100;
        }
        return fileMentionIndex.matches(str, i);
    }

    public final List<Entry> matches(String query, int limit) {
        int nameScore;
        this = this;
        Intrinsics.checkNotNullParameter(query, "query");
        List all = (List) this._entries.getValue();
        if (StringsKt.isBlank(query)) {
            return CollectionsKt.take(all, limit);
        }
        String q = query.toLowerCase(Locale.ROOT);
        String str = "toLowerCase(...)";
        Intrinsics.checkNotNullExpressionValue(q, "toLowerCase(...)");
        long now = System.currentTimeMillis();
        List scored = new ArrayList();
        Iterator it = all.iterator();
        while (it.hasNext()) {
            Entry entry = (Entry) it.next();
            String base = entry.getBasename().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(base, str);
            String path = entry.getLinuxPath().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(path, str);
            String stem = StringsKt.substringBeforeLast(base, '.', base);
            if (Intrinsics.areEqual(base, q)) {
                str = str;
                it = it;
                all = all;
                nameScore = 10000;
            } else if ((stem.length() > 0) && Intrinsics.areEqual(stem, q)) {
                str = str;
                it = it;
                all = all;
                nameScore = 9000;
            } else {
                all = all;
                str = str;
                if (StringsKt.startsWith$default(base, q, false, 2, (Object) null)) {
                    nameScore = 7000;
                    it = it;
                } else if (this.basenameWordBoundaryContains(base, q)) {
                    nameScore = 6000;
                    it = it;
                } else {
                    it = it;
                    if (StringsKt.contains$default(base, q, false, 2, (Object) null)) {
                        nameScore = 4000;
                    } else if (this.anyPathComponentMatches(path, q)) {
                        nameScore = 2000;
                    } else {
                        nameScore = StringsKt.contains$default(path, q, false, 2, (Object) null) ? 1000 : 0;
                    }
                }
            }
            if (nameScore != 0) {
                int scopeScore = entry.getScope().getRankBoost();
                int topLevelBonus = this.isTopLevelScopeRoot(entry) ? 50 : 0;
                long ageMs = RangesKt.coerceAtLeast(now - entry.getModifiedAt(), 0L);
                int recencyBonus = RangesKt.coerceAtLeast((int) ((1.0d - RangesKt.coerceIn(ageMs / 4838400000L, 0.0d, 1.0d)) * 80.0d), 0);
                scored.add(TuplesKt.to(Integer.valueOf(nameScore + scopeScore + topLevelBonus + recencyBonus), entry));
            }
        }
        final Comparator comparator = new Comparator() { // from class: com.openminis.app.data.FileMentionIndex$matches$$inlined$compareByDescending$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Pair it2 = (Pair) t2;
                Comparable comparable = (Comparable) it2.getFirst();
                Pair it3 = (Pair) t;
                return ComparisonsKt.compareValues(comparable, (Comparable) it3.getFirst());
            }
        };
        final Comparator comparator2 = new Comparator() { // from class: com.openminis.app.data.FileMentionIndex$matches$$inlined$thenBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                Pair it2 = (Pair) t;
                Integer numValueOf = Integer.valueOf(((FileMentionIndex.Entry) it2.getSecond()).getScope().getOrder());
                Pair it3 = (Pair) t2;
                return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(((FileMentionIndex.Entry) it3.getSecond()).getScope().getOrder()));
            }
        };
        final Comparator comparator3 = new Comparator() { // from class: com.openminis.app.data.FileMentionIndex$matches$$inlined$thenByDescending$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator2.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                Pair it2 = (Pair) t2;
                Long lValueOf = Long.valueOf(((FileMentionIndex.Entry) it2.getSecond()).getModifiedAt());
                Pair it3 = (Pair) t;
                return ComparisonsKt.compareValues(lValueOf, Long.valueOf(((FileMentionIndex.Entry) it3.getSecond()).getModifiedAt()));
            }
        };
        Iterable $this$map$iv = CollectionsKt.take(CollectionsKt.sortedWith(scored, new Comparator() { // from class: com.openminis.app.data.FileMentionIndex$matches$$inlined$thenBy$2
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator3.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                Pair it2 = (Pair) t;
                Integer numValueOf = Integer.valueOf(((FileMentionIndex.Entry) it2.getSecond()).getLinuxPath().length());
                Pair it3 = (Pair) t2;
                return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(((FileMentionIndex.Entry) it3.getSecond()).getLinuxPath().length()));
            }
        }), limit);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Pair it2 = (Pair) item$iv$iv;
            destination$iv$iv.add((Entry) it2.getSecond());
        }
        return (List) destination$iv$iv;
    }

    private final boolean basenameWordBoundaryContains(String base, String query) {
        Object element$iv;
        int it;
        if (!(query.length() == 0)) {
            if (!(base.length() == 0)) {
                Set separators = SetsKt.setOf(new Character[]{'_', '-', ' ', '.', '/'});
                int i = 0;
                while (i < base.length()) {
                    if (StringsKt.startsWith$default(base, query, i, false, 4, (Object) null)) {
                        return true;
                    }
                    Iterable $this$firstOrNull$iv = RangesKt.until(i, base.length());
                    Iterator it2 = $this$firstOrNull$iv.iterator();
                    do {
                        if (!it2.hasNext()) {
                            element$iv = null;
                            break;
                        }
                        element$iv = it2.next();
                        it = ((Number) element$iv).intValue();
                    } while (!separators.contains(Character.valueOf(base.charAt(it))));
                    Integer num = (Integer) element$iv;
                    if (num == null) {
                        return false;
                    }
                    int sep = num.intValue();
                    i = sep + 1;
                }
                return false;
            }
        }
        return false;
    }

    private final boolean anyPathComponentMatches(String path, String query) {
        Iterable $this$any$iv = StringsKt.split$default(path, new char[]{'/'}, false, 0, 6, (Object) null);
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String it = (String) element$iv;
            if (StringsKt.contains$default(it, query, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isTopLevelScopeRoot(Entry entry) {
        if (!entry.isDirectory()) {
            return false;
        }
        List<String> tops = CollectionsKt.listOf(new String[]{"/var/minis/skills/", "/var/minis/mounts/", "/var/minis/shared/"});
        for (String top : tops) {
            if (StringsKt.startsWith$default(entry.getLinuxPath(), top, false, 2, (Object) null)) {
                String rest = StringsKt.removePrefix(entry.getLinuxPath(), top);
                return (rest.length() > 0) && !StringsKt.contains$default(rest, '/', false, 2, (Object) null);
            }
        }
        return false;
    }
}
