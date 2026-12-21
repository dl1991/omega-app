package com.mibot.core.usage;

import com.mibot.core.model.Usage;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: UsageLedger.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes6.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 62\u00020\u0001:\u000256B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\"\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010+\u001a\u00020\tH\u0016J\u0006\u0010,\u001a\u00020-J\u0006\u0010.\u001a\u00020&J\b\u0010/\u001a\u00020\u0006H\u0002J\b\u00100\u001a\u00020&H\u0002J\b\u00101\u001a\u00020\u0015H\u0002J\b\u00102\u001a\u00020&H\u0002J\u0010\u00103\u001a\u00020&2\u0006\u00104\u001a\u00020\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010j\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0010j\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\"¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00067"}, d2 = {"Lcom/mibot/core/usage/UsageLedger;", "Lcom/mibot/core/usage/UsageSink;", "file", "Ljava/io/File;", "now", "Lkotlin/Function0;", "", "flushDelayMs", "keepDays", "", "<init>", "(Ljava/io/File;Lkotlin/jvm/functions/Function0;JI)V", "lock", "", "writeLock", "cells", "Ljava/util/HashMap;", "Lcom/mibot/core/usage/UsageLedger$Cell;", "Lcom/mibot/core/usage/UsageCounts;", "Lkotlin/collections/HashMap;", "names", "", "dirty", "", "flushQueued", "writer", "Ljava/util/concurrent/ScheduledExecutorService;", "getWriter", "()Ljava/util/concurrent/ScheduledExecutorService;", "writer$delegate", "Lkotlin/Lazy;", "_version", "Lkotlinx/coroutines/flow/MutableStateFlow;", "version", "Lkotlinx/coroutines/flow/StateFlow;", "getVersion", "()Lkotlinx/coroutines/flow/StateFlow;", "record", "", "source", "Lcom/mibot/core/usage/UsageSource;", "usage", "Lcom/mibot/core/model/Usage;", "httpAttempts", "snapshot", "Lcom/mibot/core/usage/UsageSnapshot;", "flush", "cutoffHour", "prune", "serialize", "load", "writeAtomically", "text", "Cell", "Companion", "core"}, k = UsageLedger.FORMAT, mv = {2, UsageLedger.FORMAT, 0}, xi = 48)
public final class UsageLedger implements UsageSink {
    private static final int FORMAT = 1;
    public static final long HOUR_MS = 3600000;
    public static final int KEEP_DAYS = 400;
    private final MutableStateFlow<Long> _version;
    private final HashMap<Cell, UsageCounts> cells;
    private boolean dirty;
    private final File file;
    private final long flushDelayMs;
    private boolean flushQueued;
    private final int keepDays;
    private final Object lock;
    private final HashMap<String, String> names;
    private final Function0<Long> now;
    private final StateFlow<Long> version;
    private final Object writeLock;

    /* JADX INFO: renamed from: writer$delegate, reason: from kotlin metadata */
    private final Lazy writer;

    public UsageLedger(File file, Function0<Long> function0, long flushDelayMs, int keepDays) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(function0, "now");
        this.file = file;
        this.now = function0;
        this.flushDelayMs = flushDelayMs;
        this.keepDays = keepDays;
        this.lock = new Object();
        this.writeLock = new Object();
        this.cells = new HashMap<>();
        this.names = new HashMap<>();
        this.writer = LazyKt.lazy(new Function0() { // from class: com.mibot.core.usage.UsageLedger$$ExternalSyntheticLambda5
            public final Object invoke() {
                return UsageLedger.writer_delegate$lambda$2();
            }
        });
        this._version = StateFlowKt.MutableStateFlow(0L);
        this.version = FlowKt.asStateFlow(this._version);
        load();
    }

    public /* synthetic */ UsageLedger(File file, Function0 function0, long j, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i2 & 2) != 0 ? AnonymousClass1.INSTANCE : function0, (i2 & 4) != 0 ? 2000L : j, (i2 & 8) != 0 ? 400 : i);
    }

    /* JADX INFO: renamed from: com.mibot.core.usage.UsageLedger$1, reason: invalid class name */
    /* JADX INFO: compiled from: UsageLedger.kt */
    @Metadata(k = 3, mv = {2, UsageLedger.FORMAT, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Long m8invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: UsageLedger.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/usage/UsageLedger$Cell;", "", "hour", "", "key", "Lcom/mibot/core/usage/UsageKey;", "<init>", "(JLcom/mibot/core/usage/UsageKey;)V", "getHour", "()J", "getKey", "()Lcom/mibot/core/usage/UsageKey;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "core"}, k = UsageLedger.FORMAT, mv = {2, UsageLedger.FORMAT, 0}, xi = 48)
    static final /* data */ class Cell {
        private final long hour;
        private final UsageKey key;

        public static /* synthetic */ Cell copy$default(Cell cell, long j, UsageKey usageKey, int i, Object obj) {
            if ((i & UsageLedger.FORMAT) != 0) {
                j = cell.hour;
            }
            if ((i & 2) != 0) {
                usageKey = cell.key;
            }
            return cell.copy(j, usageKey);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getHour() {
            return this.hour;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final UsageKey getKey() {
            return this.key;
        }

        public final Cell copy(long hour, UsageKey key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return new Cell(hour, key);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Cell)) {
                return false;
            }
            Cell cell = (Cell) other;
            return this.hour == cell.hour && Intrinsics.areEqual(this.key, cell.key);
        }

        public int hashCode() {
            return (Long.hashCode(this.hour) * 31) + this.key.hashCode();
        }

        public String toString() {
            return "Cell(hour=" + this.hour + ", key=" + this.key + ")";
        }

        public Cell(long hour, UsageKey key) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.hour = hour;
            this.key = key;
        }

        public final long getHour() {
            return this.hour;
        }

        public final UsageKey getKey() {
            return this.key;
        }
    }

    private final ScheduledExecutorService getWriter() {
        Object value = this.writer.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ScheduledExecutorService) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScheduledExecutorService writer_delegate$lambda$2() {
        return Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: com.mibot.core.usage.UsageLedger$$ExternalSyntheticLambda6
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return UsageLedger.writer_delegate$lambda$2$lambda$1(runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread writer_delegate$lambda$2$lambda$1(Runnable r) {
        Thread $this$writer_delegate_u24lambda_u242_u24lambda_u241_u24lambda_u240 = new Thread(r, "usage-ledger");
        $this$writer_delegate_u24lambda_u242_u24lambda_u241_u24lambda_u240.setDaemon(true);
        return $this$writer_delegate_u24lambda_u242_u24lambda_u241_u24lambda_u240;
    }

    public final StateFlow<Long> getVersion() {
        return this.version;
    }

    @Override // com.mibot.core.usage.UsageSink
    public void record(UsageSource source, Usage usage) {
        Intrinsics.checkNotNullParameter(source, "source");
        record(source, usage, FORMAT);
    }

    @Override // com.mibot.core.usage.UsageSink
    public void record(UsageSource source, Usage usage, int httpAttempts) {
        boolean queue;
        Object prevValue$iv;
        Object nextValue$iv;
        Intrinsics.checkNotNullParameter(source, "source");
        if (httpAttempts > 0 || usage != null) {
            Cell cell = new Cell(Math.floorDiv(((Number) this.now.invoke()).longValue(), HOUR_MS), new UsageKey(source.getProviderId(), source.getModel(), source.getPurpose()));
            UsageCounts counts = UsageCounts.INSTANCE.of(usage, httpAttempts);
            synchronized (this.lock) {
                HashMap<Cell, UsageCounts> map = this.cells;
                UsageCounts usageCounts = this.cells.get(cell);
                if (usageCounts == null) {
                    usageCounts = new UsageCounts(0L, 0L, 0L, 0L, 0L, 31, null);
                }
                map.put(cell, usageCounts.plus(counts));
                if (source.getProviderName().length() > 0 ? FORMAT : false) {
                    this.names.put(source.getProviderId(), source.getProviderName());
                }
                this.dirty = true;
                boolean z = this.flushQueued;
                this.flushQueued = true;
                queue = !z;
            }
            MutableStateFlow<Long> mutableStateFlow = this._version;
            do {
                prevValue$iv = mutableStateFlow.getValue();
                long it = ((Number) prevValue$iv).longValue();
                nextValue$iv = Long.valueOf(it + 1);
            } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
            if (queue) {
                getWriter().schedule(new Runnable() { // from class: com.mibot.core.usage.UsageLedger$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        UsageLedger.record$lambda$7(this.f$0);
                    }
                }, this.flushDelayMs, TimeUnit.MILLISECONDS);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void record$lambda$7(UsageLedger this$0) {
        try {
            Result.Companion companion = Result.Companion;
            this$0.flush();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    public final UsageSnapshot snapshot() {
        UsageSnapshot usageSnapshot;
        synchronized (this.lock) {
            int i = 0;
            Map $this$map$iv = this.cells;
            Collection destination$iv$iv = new ArrayList($this$map$iv.size());
            for (Map.Entry<Cell, UsageCounts> entry : $this$map$iv.entrySet()) {
                Cell c = entry.getKey();
                UsageCounts n = entry.getValue();
                destination$iv$iv.add(new UsageRow(c.getHour(), c.getKey(), n));
                i = i;
            }
            usageSnapshot = new UsageSnapshot((List) destination$iv$iv, new HashMap(this.names));
        }
        return usageSnapshot;
    }

    public final void flush() {
        synchronized (this.writeLock) {
            synchronized (this.lock) {
                this.flushQueued = false;
                if (this.dirty) {
                    this.dirty = false;
                    prune();
                    String text = serialize();
                    try {
                        writeAtomically(text);
                        Unit unit = Unit.INSTANCE;
                    } catch (Exception e) {
                        synchronized (this.lock) {
                            this.dirty = true;
                            Unit unit2 = Unit.INSTANCE;
                            throw e;
                        }
                    }
                }
            }
        }
    }

    private final long cutoffHour() {
        return Math.floorDiv(((Number) this.now.invoke()).longValue(), HOUR_MS) - (((long) this.keepDays) * 24);
    }

    private final void prune() {
        final long cutoff = cutoffHour();
        Set<Cell> setKeySet = this.cells.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        CollectionsKt.removeAll(setKeySet, new Function1() { // from class: com.mibot.core.usage.UsageLedger$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(UsageLedger.prune$lambda$13(cutoff, (UsageLedger.Cell) obj));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean prune$lambda$13(long $cutoff, Cell it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getHour() < $cutoff;
    }

    private final String serialize() {
        Iterable iterableKeySet = this.cells.keySet();
        Intrinsics.checkNotNullExpressionValue(iterableKeySet, "<get-keys>(...)");
        Iterable $this$map$iv = iterableKeySet;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Cell it = (Cell) item$iv$iv;
            destination$iv$iv.add(it.getKey());
        }
        final List keys = CollectionsKt.distinct((List) destination$iv$iv);
        Iterable $this$associate$iv = CollectionsKt.withIndex(keys);
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
        final Map destination$iv$iv2 = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associate$iv) {
            IndexedValue indexedValue = (IndexedValue) element$iv$iv;
            int i = indexedValue.component1();
            UsageKey k = (UsageKey) indexedValue.component2();
            Pair pair = TuplesKt.to(k, Integer.valueOf(i));
            destination$iv$iv2.put(pair.getFirst(), pair.getSecond());
        }
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "version", Integer.valueOf(FORMAT));
        JsonElementBuildersKt.putJsonObject(builder$iv, "names", new Function1() { // from class: com.mibot.core.usage.UsageLedger$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return UsageLedger.serialize$lambda$25$lambda$17(this.f$0, (JsonObjectBuilder) obj);
            }
        });
        JsonElementBuildersKt.putJsonArray(builder$iv, "keys", new Function1() { // from class: com.mibot.core.usage.UsageLedger$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return UsageLedger.serialize$lambda$25$lambda$20(keys, (JsonArrayBuilder) obj);
            }
        });
        JsonElementBuildersKt.putJsonArray(builder$iv, "rows", new Function1() { // from class: com.mibot.core.usage.UsageLedger$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return UsageLedger.serialize$lambda$25$lambda$24(this.f$0, destination$iv$iv2, (JsonArrayBuilder) obj);
            }
        });
        return builder$iv.build().toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serialize$lambda$25$lambda$17(UsageLedger this$0, JsonObjectBuilder $this$putJsonObject) {
        Intrinsics.checkNotNullParameter($this$putJsonObject, "$this$putJsonObject");
        Map $this$forEach$iv = this$0.names;
        for (Map.Entry<String, String> entry : $this$forEach$iv.entrySet()) {
            String id = entry.getKey();
            String n = entry.getValue();
            JsonElementBuildersKt.put($this$putJsonObject, id, n);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serialize$lambda$25$lambda$20(List $keys, JsonArrayBuilder $this$putJsonArray) {
        Intrinsics.checkNotNullParameter($this$putJsonArray, "$this$putJsonArray");
        List $this$forEach$iv = $keys;
        for (Object element$iv : $this$forEach$iv) {
            final UsageKey k = (UsageKey) element$iv;
            JsonElementBuildersKt.addJsonObject($this$putJsonArray, new Function1() { // from class: com.mibot.core.usage.UsageLedger$$ExternalSyntheticLambda7
                public final Object invoke(Object obj) {
                    return UsageLedger.serialize$lambda$25$lambda$20$lambda$19$lambda$18(k, (JsonObjectBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serialize$lambda$25$lambda$20$lambda$19$lambda$18(UsageKey $k, JsonObjectBuilder $this$addJsonObject) {
        Intrinsics.checkNotNullParameter($this$addJsonObject, "$this$addJsonObject");
        JsonElementBuildersKt.put($this$addJsonObject, "provider", $k.getProviderId());
        JsonElementBuildersKt.put($this$addJsonObject, "model", $k.getModel());
        JsonElementBuildersKt.put($this$addJsonObject, "purpose", $k.getPurpose().getKey());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serialize$lambda$25$lambda$24(UsageLedger this$0, final Map $index, JsonArrayBuilder $this$putJsonArray) {
        Intrinsics.checkNotNullParameter($this$putJsonArray, "$this$putJsonArray");
        Iterable iterableEntrySet = this$0.cells.entrySet();
        Intrinsics.checkNotNullExpressionValue(iterableEntrySet, "<get-entries>(...)");
        Iterable $this$sortedBy$iv = iterableEntrySet;
        Iterable $this$forEach$iv = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.mibot.core.usage.UsageLedger$serialize$lambda$25$lambda$24$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Map.Entry it = (Map.Entry) t;
                Map.Entry it2 = (Map.Entry) t2;
                return ComparisonsKt.compareValues(Long.valueOf(((UsageLedger.Cell) it.getKey()).getHour()), Long.valueOf(((UsageLedger.Cell) it2.getKey()).getHour()));
            }
        });
        for (Object element$iv : $this$forEach$iv) {
            Map.Entry entry = (Map.Entry) element$iv;
            Intrinsics.checkNotNull(entry);
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
            final Cell c = (Cell) key;
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
            final UsageCounts n = (UsageCounts) value;
            JsonElementBuildersKt.addJsonArray($this$putJsonArray, new Function1() { // from class: com.mibot.core.usage.UsageLedger$$ExternalSyntheticLambda8
                public final Object invoke(Object obj) {
                    return UsageLedger.serialize$lambda$25$lambda$24$lambda$23$lambda$22(c, $index, n, (JsonArrayBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serialize$lambda$25$lambda$24$lambda$23$lambda$22(Cell $c, Map $index, UsageCounts $n, JsonArrayBuilder $this$addJsonArray) {
        Intrinsics.checkNotNullParameter($this$addJsonArray, "$this$addJsonArray");
        $this$addJsonArray.add(JsonElementKt.JsonPrimitive(Long.valueOf($c.getHour())));
        $this$addJsonArray.add(JsonElementKt.JsonPrimitive((Number) MapsKt.getValue($index, $c.getKey())));
        $this$addJsonArray.add(JsonElementKt.JsonPrimitive(Long.valueOf($n.getInput())));
        $this$addJsonArray.add(JsonElementKt.JsonPrimitive(Long.valueOf($n.getOutput())));
        $this$addJsonArray.add(JsonElementKt.JsonPrimitive(Long.valueOf($n.getCached())));
        $this$addJsonArray.add(JsonElementKt.JsonPrimitive(Long.valueOf($n.getCalls())));
        $this$addJsonArray.add(JsonElementKt.JsonPrimitive(Long.valueOf($n.getCallsWithoutUsage())));
        return Unit.INSTANCE;
    }

    private final void load() {
        Object obj;
        Map jsonObject;
        if (this.file.isFile()) {
            try {
                Result.Companion companion = Result.Companion;
                UsageLedger $this$load_u24lambda_u2430 = this;
                int i = 0;
                JsonObject root = JsonElementKt.getJsonObject(Json.Default.parseToJsonElement(FilesKt.readText$default($this$load_u24lambda_u2430.file, (Charset) null, FORMAT, (Object) null)));
                JsonElement jsonElement = (JsonElement) root.get("names");
                if (jsonElement != null && (jsonObject = JsonElementKt.getJsonObject(jsonElement)) != null) {
                    Map $this$forEach$iv = jsonObject;
                    for (Map.Entry element$iv : $this$forEach$iv.entrySet()) {
                        String id = (String) element$iv.getKey();
                        JsonElement n = (JsonElement) element$iv.getValue();
                        $this$load_u24lambda_u2430.names.put(id, JsonElementKt.getJsonPrimitive(n).getContent());
                    }
                }
                JsonElement jsonElement2 = (JsonElement) root.get("keys");
                Iterable iterableEmptyList = (List) (jsonElement2 != null ? JsonElementKt.getJsonArray(jsonElement2) : null);
                if (iterableEmptyList == null) {
                    iterableEmptyList = CollectionsKt.emptyList();
                }
                Iterable $this$map$iv = iterableEmptyList;
                int $i$f$map = 0;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    JsonElement e = (JsonElement) item$iv$iv;
                    Map jsonObject2 = JsonElementKt.getJsonObject(e);
                    destination$iv$iv.add(new UsageKey(JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject2, "provider")).getContent(), JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject2, "model")).getContent(), UsagePurpose.INSTANCE.of(JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject2, "purpose")).getContent())));
                    i = i;
                    $this$map$iv = $this$map$iv;
                    $i$f$map = $i$f$map;
                }
                List keys = (List) destination$iv$iv;
                long cutoff = $this$load_u24lambda_u2430.cutoffHour();
                JsonElement jsonElement3 = (JsonElement) root.get("rows");
                Iterable iterableEmptyList2 = (List) (jsonElement3 != null ? JsonElementKt.getJsonArray(jsonElement3) : null);
                if (iterableEmptyList2 == null) {
                    iterableEmptyList2 = CollectionsKt.emptyList();
                }
                Iterable<Iterable> $this$forEach$iv2 = iterableEmptyList2;
                for (Iterable iterable : $this$forEach$iv2) {
                    Intrinsics.checkNotNull(iterable, "null cannot be cast to non-null type kotlinx.serialization.json.JsonArray");
                    Iterable $this$map$iv2 = (JsonArray) iterable;
                    JsonObject root2 = root;
                    Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                    for (Object item$iv$iv2 : $this$map$iv2) {
                        JsonElement it = (JsonElement) item$iv$iv2;
                        destination$iv$iv2.add(JsonElementKt.getJsonPrimitive(it));
                    }
                    List r = (List) destination$iv$iv2;
                    long hour = JsonElementKt.getLong((JsonPrimitive) r.get(0));
                    if (hour >= cutoff) {
                        Cell cell = new Cell(hour, (UsageKey) keys.get(JsonElementKt.getInt((JsonPrimitive) r.get(FORMAT))));
                        UsageCounts n2 = new UsageCounts(JsonElementKt.getLong((JsonPrimitive) r.get(2)), JsonElementKt.getLong((JsonPrimitive) r.get(3)), JsonElementKt.getLong((JsonPrimitive) r.get(4)), JsonElementKt.getLong((JsonPrimitive) r.get(5)), JsonElementKt.getLong((JsonPrimitive) r.get(6)));
                        HashMap<Cell, UsageCounts> map = $this$load_u24lambda_u2430.cells;
                        UsageCounts usageCounts = $this$load_u24lambda_u2430.cells.get(cell);
                        if (usageCounts == null) {
                            usageCounts = new UsageCounts(0L, 0L, 0L, 0L, 0L, 31, null);
                        }
                        map.put(cell, usageCounts.plus(n2));
                    }
                    root = root2;
                    keys = keys;
                }
                obj = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.exceptionOrNull-impl(obj) != null) {
                this.cells.clear();
                this.names.clear();
            }
        }
    }

    private final void writeAtomically(String text) {
        File parentFile = this.file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        File tmp = new File(this.file.getParentFile(), this.file.getName() + ".tmp");
        FilesKt.writeText$default(tmp, text, (Charset) null, 2, (Object) null);
        if (!tmp.renameTo(this.file)) {
            this.file.delete();
            if (!tmp.renameTo(this.file)) {
                throw new IllegalStateException(("cannot write " + this.file.getName()).toString());
            }
        }
    }
}
