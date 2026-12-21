package com.mibot.core.record;

import java.io.File;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: RunMetricsStore.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes13.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000fJ\u001b\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0012J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nJ\"\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\r2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0019J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002J\u0016\u0010\u001b\u001a\u00020\u00142\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/mibot/core/record/RunMetricsStore;", "", "file", "Ljava/io/File;", "keep", "", "<init>", "(Ljava/io/File;I)V", "all", "", "Lcom/mibot/core/record/RunMetrics;", "byIds", "", "", "runIds", "", "recent", "n", "(Ljava/lang/Integer;)Ljava/util/List;", "append", "", "m", "update", "runId", "change", "Lkotlin/Function1;", "read", "write", "list", "Companion", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RunMetricsStore {
    public static final int DEFAULT_KEEP = 500;
    public static final String FILE_NAME = "run-metrics.jsonl";
    private final File file;
    private final int keep;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Object LOCK = new Object();
    private static final Json JSON = JsonKt.Json$default((Json) null, new Function1() { // from class: com.mibot.core.record.RunMetricsStore$$ExternalSyntheticLambda4
        public final Object invoke(Object obj) {
            return RunMetricsStore.JSON$lambda$23((JsonBuilder) obj);
        }
    }, 1, (Object) null);
    private static final Json EXPORT = JsonKt.Json$default((Json) null, new Function1() { // from class: com.mibot.core.record.RunMetricsStore$$ExternalSyntheticLambda5
        public final Object invoke(Object obj) {
            return RunMetricsStore.EXPORT$lambda$24((JsonBuilder) obj);
        }
    }, 1, (Object) null);

    public RunMetricsStore(File file, int keep) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.file = file;
        this.keep = keep;
        if (!(this.keep > 0)) {
            throw new IllegalArgumentException("keep must be positive".toString());
        }
    }

    public /* synthetic */ RunMetricsStore(File file, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i2 & 2) != 0 ? DEFAULT_KEEP : i);
    }

    public final List<RunMetrics> all() {
        List<RunMetrics> list;
        synchronized (LOCK) {
            list = read();
        }
        return list;
    }

    public final Map<String, RunMetrics> byIds(final Set<String> runIds) {
        Map destination$iv$iv;
        Object obj;
        Intrinsics.checkNotNullParameter(runIds, "runIds");
        synchronized (LOCK) {
            Set<String> $this$filter$iv = runIds;
            Collection destination$iv$iv2 = new ArrayList();
            Iterator it = $this$filter$iv.iterator();
            while (true) {
                boolean z = true;
                if (!it.hasNext()) {
                    break;
                }
                Object element$iv$iv = it.next();
                String it2 = (String) element$iv$iv;
                if (it2.length() <= 0) {
                    z = false;
                }
                if (z) {
                    destination$iv$iv2.add(element$iv$iv);
                }
            }
            final List ids = (List) destination$iv$iv2;
            if (ids.isEmpty() || !this.file.isFile()) {
                destination$iv$iv = MapsKt.emptyMap();
            } else {
                try {
                    Result.Companion companion = Result.Companion;
                    RunMetricsStore $this$byIds_u24lambda_u2410_u24lambda_u243 = this;
                    obj = Result.constructor-impl(FilesKt.readLines$default($this$byIds_u24lambda_u2410_u24lambda_u243.file, (Charset) null, 1, (Object) null));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                List listEmptyList = CollectionsKt.emptyList();
                if (Result.isFailure-impl(obj)) {
                    obj = listEmptyList;
                }
                List lines = (List) obj;
                Sequence $this$associateBy$iv = SequencesKt.filter(SequencesKt.mapNotNull(SequencesKt.filter(CollectionsKt.asSequence(lines), new Function1() { // from class: com.mibot.core.record.RunMetricsStore$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(RunMetricsStore.byIds$lambda$10$lambda$5(ids, (String) obj2));
                    }
                }), new Function1() { // from class: com.mibot.core.record.RunMetricsStore$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj2) {
                        return RunMetricsStore.byIds$lambda$10$lambda$7(this.f$0, (String) obj2);
                    }
                }), new Function1() { // from class: com.mibot.core.record.RunMetricsStore$$ExternalSyntheticLambda3
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(RunMetricsStore.byIds$lambda$10$lambda$8(runIds, (RunMetrics) obj2));
                    }
                });
                destination$iv$iv = new LinkedHashMap();
                for (Object element$iv$iv2 : $this$associateBy$iv) {
                    RunMetrics it3 = (RunMetrics) element$iv$iv2;
                    destination$iv$iv.put(it3.getRunId(), element$iv$iv2);
                }
            }
        }
        return destination$iv$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean byIds$lambda$10$lambda$5(List $ids, String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        List $this$any$iv = $ids;
        if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String it = (String) element$iv;
            if (StringsKt.contains$default(line, it, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RunMetrics byIds$lambda$10$lambda$7(RunMetricsStore this$0, String it) {
        Object obj;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl((RunMetrics) JSON.decodeFromString(RunMetrics.INSTANCE.serializer(), it));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        return (RunMetrics) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean byIds$lambda$10$lambda$8(Set $runIds, RunMetrics it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return $runIds.contains(it.getRunId());
    }

    public final List<RunMetrics> recent(Integer n) {
        List<RunMetrics> listAll = all();
        return n == null ? listAll : CollectionsKt.takeLast(listAll, n.intValue());
    }

    public final void append(RunMetrics m) throws Throwable {
        Intrinsics.checkNotNullParameter(m, "m");
        synchronized (LOCK) {
            try {
                Iterable $this$filter$iv = read();
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    RunMetrics it = (RunMetrics) element$iv$iv;
                    boolean z = true;
                    if (!(m.getRunId().length() == 0) && Intrinsics.areEqual(it.getRunId(), m.getRunId())) {
                        z = false;
                    }
                    if (z) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                try {
                    write(CollectionsKt.plus((List) destination$iv$iv, m));
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public final void update(String runId, Function1<? super RunMetrics, RunMetrics> change) {
        Intrinsics.checkNotNullParameter(runId, "runId");
        Intrinsics.checkNotNullParameter(change, "change");
        synchronized (LOCK) {
            Iterable iterable = read();
            Iterable $this$none$iv = iterable;
            boolean z = true;
            if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                for (Object element$iv : $this$none$iv) {
                    if (Intrinsics.areEqual(((RunMetrics) element$iv).getRunId(), runId)) {
                        z = false;
                        break;
                    }
                }
            }
            if (!z) {
                Iterable $this$map$iv = iterable;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    RunMetrics it = (RunMetrics) item$iv$iv;
                    if (Intrinsics.areEqual(it.getRunId(), runId)) {
                        it = (RunMetrics) change.invoke(it);
                    }
                    destination$iv$iv.add(it);
                }
                write((List) destination$iv$iv);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    private final List<RunMetrics> read() {
        Object obj;
        Object obj2;
        if (!this.file.isFile()) {
            return CollectionsKt.emptyList();
        }
        try {
            Result.Companion companion = Result.Companion;
            RunMetricsStore $this$read_u24lambda_u2417 = this;
            obj = Result.constructor-impl(FilesKt.readLines$default($this$read_u24lambda_u2417.file, (Charset) null, 1, (Object) null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.isFailure-impl(obj)) {
            obj = listEmptyList;
        }
        Iterable lines = (List) obj;
        Iterable $this$filter$iv = lines;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (!StringsKt.isBlank(it)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$mapNotNull$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            String it2 = (String) element$iv$iv$iv;
            try {
                Result.Companion companion3 = Result.Companion;
                RunMetricsStore runMetricsStore = this;
                obj2 = Result.constructor-impl((RunMetrics) JSON.decodeFromString(RunMetrics.INSTANCE.serializer(), it2));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = null;
            }
            RunMetrics runMetrics = (RunMetrics) obj2;
            if (runMetrics != null) {
                destination$iv$iv2.add(runMetrics);
            }
        }
        return (List) destination$iv$iv2;
    }

    private final void write(List<RunMetrics> list) {
        try {
            Result.Companion companion = Result.Companion;
            RunMetricsStore $this$write_u24lambda_u2422 = this;
            File parentFile = $this$write_u24lambda_u2422.file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            File tmp = new File($this$write_u24lambda_u2422.file.getPath() + ".tmp");
            FilesKt.writeText$default(tmp, CollectionsKt.joinToString$default(CollectionsKt.takeLast(list, $this$write_u24lambda_u2422.keep), "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.core.record.RunMetricsStore$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return RunMetricsStore.write$lambda$22$lambda$21((RunMetrics) obj);
                }
            }, 30, (Object) null), (Charset) null, 2, (Object) null);
            Result.constructor-impl(Files.move(tmp.toPath(), $this$write_u24lambda_u2422.file.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence write$lambda$22$lambda$21(RunMetrics it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return JSON.encodeToString(RunMetrics.INSTANCE.serializer(), it) + "\n";
    }

    /* JADX INFO: compiled from: RunMetricsStore.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\r\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0011\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/record/RunMetricsStore$Companion;", "", "<init>", "()V", "DEFAULT_KEEP", "", "FILE_NAME", "", "LOCK", "JSON", "Lkotlinx/serialization/json/Json;", "getJSON", "()Lkotlinx/serialization/json/Json;", "export", "list", "", "Lcom/mibot/core/record/RunMetrics;", "EXPORT", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Json getJSON() {
            return RunMetricsStore.JSON;
        }

        public final String export(List<RunMetrics> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            return RunMetricsStore.EXPORT.encodeToString(BuiltinSerializersKt.ListSerializer(RunMetrics.INSTANCE.serializer()), list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit JSON$lambda$23(JsonBuilder $this$Json) {
        Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
        $this$Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EXPORT$lambda$24(JsonBuilder $this$Json) {
        Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
        $this$Json.setEncodeDefaults(true);
        return Unit.INSTANCE;
    }
}
