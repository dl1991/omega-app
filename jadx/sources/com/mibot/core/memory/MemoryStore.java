package com.mibot.core.memory;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.data.db.FolderEntity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: MemoryStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 L2\u00020\u0001:\u0001LB5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u001f\u001a\u00020\u0013J\u0010\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0002J9\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\b2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\b0\u00162\u0006\u0010,\u001a\u00020-¢\u0006\u0004\b.\u0010/J=\u00100\u001a\b\u0012\u0004\u0012\u0002010&2\u0006\u00102\u001a\u00020\b2\u0006\u0010*\u001a\u00020\b2\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00162\b\u0010,\u001a\u0004\u0018\u00010-¢\u0006\u0004\b3\u00104J\u001b\u00105\u001a\b\u0012\u0004\u0012\u0002060&2\u0006\u00102\u001a\u00020\b¢\u0006\u0004\b7\u00108J\u000e\u00109\u001a\u00020\u00132\u0006\u0010:\u001a\u00020\bJ\u000e\u0010;\u001a\u00020\u00132\u0006\u00102\u001a\u00020\bJ\u0016\u0010<\u001a\u00020=2\u0006\u00102\u001a\u00020\b2\u0006\u0010>\u001a\u00020\u0013J\u0014\u0010?\u001a\u00020=2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0016J\u0006\u0010@\u001a\u00020=J(\u0010A\u001a\u0004\u0018\u00010B2\u0006\u0010*\u001a\u00020\b2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\b0\u00162\u0006\u0010,\u001a\u00020-H\u0002J\u0010\u0010C\u001a\u00020\b2\u0006\u0010*\u001a\u00020\bH\u0002J\u001c\u0010D\u001a\b\u0012\u0004\u0012\u00020\b0\u00162\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\b0\u0016H\u0002J\u0016\u0010E\u001a\u00020=2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002J+\u0010G\u001a\u0002HH\"\b\b\u0000\u0010H*\u00020#2\u0012\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u0002HH0JH\u0002¢\u0006\u0002\u0010KR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR*\u0010!\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020#0\"j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020#`$X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006M"}, d2 = {"Lcom/mibot/core/memory/MemoryStore;", "", "persistence", "Lcom/mibot/core/memory/MemoryPersistence;", "clock", "Lkotlin/Function0;", "", "ids", "", "limit", "", "<init>", "(Lcom/mibot/core/memory/MemoryPersistence;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;I)V", "getClock", "()Lkotlin/jvm/functions/Function0;", "getLimit", "()I", "lock", "loaded", "", "_items", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/mibot/core/memory/MemoryItem;", "items", "Lkotlinx/coroutines/flow/StateFlow;", "getItems", "()Lkotlinx/coroutines/flow/StateFlow;", "available", "getAvailable", "()Z", "reloadIfNeeded", "tryLoad", "undos", "Ljava/util/LinkedHashMap;", "Lcom/mibot/core/memory/Change;", "Lkotlin/collections/LinkedHashMap;", "add", "Lkotlin/Result;", "Lcom/mibot/core/memory/Change$Added;", "kind", "Lcom/mibot/core/memory/MemoryKind;", "content", "keywords", "source", "Lcom/mibot/core/memory/MemorySource;", "add-BWLJW6A", "(Lcom/mibot/core/memory/MemoryKind;Ljava/lang/String;Ljava/util/List;Lcom/mibot/core/memory/MemorySource;)Ljava/lang/Object;", "update", "Lcom/mibot/core/memory/Change$Updated;", "id", "update-BWLJW6A", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/mibot/core/memory/MemorySource;)Ljava/lang/Object;", "forget", "Lcom/mibot/core/memory/Change$Forgot;", "forget-IoAF18A", "(Ljava/lang/String;)Ljava/lang/Object;", "undo", HelperHandoff.KEY_TOKEN, "approve", "setPinned", "", "pinned", "markUsed", "clearAll", "check", "Lcom/mibot/core/memory/MemoryRejected;", "clean", "cleanKeywords", "commit", HelperHandoff.KEY_NEXT, "remember", "C", "make", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function1;)Lcom/mibot/core/memory/Change;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MemoryStore {
    public static final int MAX_CONTENT = 200;
    public static final int MAX_KEYWORDS = 8;
    public static final int UNDO_KEEP = 50;
    private final MutableStateFlow<List<MemoryItem>> _items;
    private final Function0<Long> clock;
    private final Function0<String> ids;
    private final StateFlow<List<MemoryItem>> items;
    private final int limit;
    private volatile boolean loaded;
    private final Object lock;
    private final MemoryPersistence persistence;
    private final LinkedHashMap<String, Change> undos;
    private static final Regex WHITESPACE = new Regex("\\s+");

    public MemoryStore(MemoryPersistence persistence, Function0<Long> clock, Function0<String> ids, int limit) {
        Intrinsics.checkNotNullParameter(persistence, "persistence");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(ids, "ids");
        this.persistence = persistence;
        this.clock = clock;
        this.ids = ids;
        this.limit = limit;
        this.lock = new Object();
        List<MemoryItem> listTryLoad = tryLoad();
        this._items = StateFlowKt.MutableStateFlow(listTryLoad == null ? CollectionsKt.emptyList() : listTryLoad);
        this.items = FlowKt.asStateFlow(this._items);
        this.undos = new LinkedHashMap<>();
    }

    public /* synthetic */ MemoryStore(MemoryPersistence memoryPersistence, Function0 function0, Function0 function1, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(memoryPersistence, function0, function1, (i2 & 8) != 0 ? 500 : i);
    }

    public final Function0<Long> getClock() {
        return this.clock;
    }

    public final int getLimit() {
        return this.limit;
    }

    public final StateFlow<List<MemoryItem>> getItems() {
        return this.items;
    }

    /* JADX INFO: renamed from: getAvailable, reason: from getter */
    public final boolean getLoaded() {
        return this.loaded;
    }

    public final boolean reloadIfNeeded() {
        synchronized (this.lock) {
            if (this.loaded) {
                return true;
            }
            List<MemoryItem> listTryLoad = tryLoad();
            if (listTryLoad == null) {
                return false;
            }
            this._items.setValue(listTryLoad);
            return true;
        }
    }

    private final List<MemoryItem> tryLoad() {
        try {
            List<MemoryItem> listLoad = this.persistence.load();
            this.loaded = true;
            return listLoad;
        } catch (Exception e) {
            return null;
        }
    }

    /* JADX INFO: renamed from: add-BWLJW6A, reason: not valid java name */
    public final Object m8763addBWLJW6A(MemoryKind kind, String content, List<String> keywords, MemorySource source) throws Throwable {
        Object obj;
        boolean z;
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(keywords, "keywords");
        Intrinsics.checkNotNullParameter(source, "source");
        Object obj2 = this.lock;
        synchronized (obj2) {
            try {
                if (!reloadIfNeeded()) {
                    Result.Companion companion = Result.INSTANCE;
                    return Result.m13175constructorimpl(ResultKt.createFailure(new MemoryRejected("unavailable")));
                }
                String text = clean(content);
                List<String> listCleanKeywords = cleanKeywords(keywords);
                MemoryRejected it = check(text, listCleanKeywords, source);
                if (it != null) {
                    Result.Companion companion2 = Result.INSTANCE;
                    return Result.m13175constructorimpl(ResultKt.createFailure(it));
                }
                if (this._items.getValue().size() >= this.limit) {
                    Result.Companion companion3 = Result.INSTANCE;
                    return Result.m13175constructorimpl(ResultKt.createFailure(new MemoryRejected("memory_full")));
                }
                long now = this.clock.invoke().longValue();
                String id = this.ids.invoke();
                Iterable $this$any$iv = this._items.getValue();
                if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                    Iterator it2 = $this$any$iv.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            Object element$iv = it2.next();
                            if (Intrinsics.areEqual(((MemoryItem) element$iv).getId(), id)) {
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
                    Result.Companion companion4 = Result.INSTANCE;
                    return Result.m13175constructorimpl(ResultKt.createFailure(new MemoryRejected("duplicate_id")));
                }
                obj = obj2;
                try {
                    final MemoryItem item = new MemoryItem(id, kind, text, (List) listCleanKeywords, source, kind == MemoryKind.procedure ? MemoryStatus.pending : MemoryStatus.active, false, now, now, (Long) null, 0, (String) null, 3648, (DefaultConstructorMarker) null);
                    commit(CollectionsKt.plus((Collection<? extends MemoryItem>) this._items.getValue(), item));
                    Result.Companion companion5 = Result.INSTANCE;
                    Object objM13175constructorimpl = Result.m13175constructorimpl(remember(new Function1() { // from class: com.mibot.core.memory.MemoryStore$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return MemoryStore.add_BWLJW6A$lambda$5$lambda$4(item, (String) obj3);
                        }
                    }));
                    return objM13175constructorimpl;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                obj = obj2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Change.Added add_BWLJW6A$lambda$5$lambda$4(MemoryItem $item, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new Change.Added($item, it);
    }

    /* JADX INFO: renamed from: update-BWLJW6A, reason: not valid java name */
    public final Object m8765updateBWLJW6A(String id, String content, List<String> keywords, MemorySource source) {
        List<String> keywords2;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(content, "content");
        synchronized (this.lock) {
            int i = 0;
            if (!reloadIfNeeded()) {
                Result.Companion companion = Result.INSTANCE;
                return Result.m13175constructorimpl(ResultKt.createFailure(new MemoryRejected("unavailable")));
            }
            Iterable $this$filter$iv = this._items.getValue();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                if (Intrinsics.areEqual(((MemoryItem) element$iv$iv).getId(), id)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            List matches = (List) destination$iv$iv;
            int size = matches.size();
            boolean z = true;
            if (size > 1) {
                Result.Companion companion2 = Result.INSTANCE;
                return Result.m13175constructorimpl(ResultKt.createFailure(new MemoryRejected("duplicate_id")));
            }
            final MemoryItem before = (MemoryItem) CollectionsKt.singleOrNull(matches);
            if (before == null) {
                Result.Companion companion3 = Result.INSTANCE;
                return Result.m13175constructorimpl(ResultKt.createFailure(new MemoryRejected("not_found")));
            }
            String text = clean(content);
            if (keywords == null || (keywords2 = cleanKeywords(keywords)) == null) {
                keywords2 = before.getKeywords();
            }
            List<String> list = keywords2;
            MemorySource src = source == null ? before.getSource() : source;
            MemoryRejected it = check(text, list, src);
            if (it != null) {
                Result.Companion companion4 = Result.INSTANCE;
                return Result.m13175constructorimpl(ResultKt.createFailure(it));
            }
            if (before.getKind() != MemoryKind.procedure || source == null || Intrinsics.areEqual(source.getType(), FolderEntity.ORIGIN_MANUAL)) {
                z = false;
            }
            boolean reapprove = z;
            final MemoryItem item = before.copy((4063 & 1) != 0 ? before.id : null, (4063 & 2) != 0 ? before.kind : null, (4063 & 4) != 0 ? before.content : text, (4063 & 8) != 0 ? before.keywords : list, (4063 & 16) != 0 ? before.source : src, (4063 & 32) != 0 ? before.status : reapprove ? MemoryStatus.pending : before.getStatus(), (4063 & 64) != 0 ? before.pinned : false, (4063 & 128) != 0 ? before.createdAt : 0L, (4063 & 256) != 0 ? before.updatedAt : this.clock.invoke().longValue(), (4063 & 512) != 0 ? before.lastUsedAt : null, (4063 & 1024) != 0 ? before.useCount : 0, (4063 & 2048) != 0 ? before.replaces : !Intrinsics.areEqual(text, before.getContent()) ? before.getContent() : before.getReplaces());
            Iterable $this$map$iv = this._items.getValue();
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                MemoryItem it2 = (MemoryItem) item$iv$iv;
                int i2 = i;
                if (Intrinsics.areEqual(it2.getId(), id)) {
                    it2 = item;
                }
                destination$iv$iv2.add(it2);
                i = i2;
            }
            commit((List) destination$iv$iv2);
            Result.Companion companion5 = Result.INSTANCE;
            return Result.m13175constructorimpl(remember(new Function1() { // from class: com.mibot.core.memory.MemoryStore$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MemoryStore.update_BWLJW6A$lambda$10$lambda$9(item, before, (String) obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Change.Updated update_BWLJW6A$lambda$10$lambda$9(MemoryItem $item, MemoryItem $before, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new Change.Updated($item, $before, it);
    }

    /* JADX INFO: renamed from: forget-IoAF18A, reason: not valid java name */
    public final Object m8764forgetIoAF18A(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        synchronized (this.lock) {
            if (!reloadIfNeeded()) {
                Result.Companion companion = Result.INSTANCE;
                return Result.m13175constructorimpl(ResultKt.createFailure(new MemoryRejected("unavailable")));
            }
            Iterable $this$filter$iv = this._items.getValue();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                MemoryItem it = (MemoryItem) element$iv$iv;
                if (Intrinsics.areEqual(it.getId(), id)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            List matches = (List) destination$iv$iv;
            if (matches.size() > 1) {
                Result.Companion companion2 = Result.INSTANCE;
                return Result.m13175constructorimpl(ResultKt.createFailure(new MemoryRejected("duplicate_id")));
            }
            final MemoryItem before = (MemoryItem) CollectionsKt.singleOrNull(matches);
            if (before == null) {
                Result.Companion companion3 = Result.INSTANCE;
                return Result.m13175constructorimpl(ResultKt.createFailure(new MemoryRejected("not_found")));
            }
            Iterable $this$filter$iv2 = this._items.getValue();
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv2) {
                MemoryItem it2 = (MemoryItem) element$iv$iv2;
                if (!Intrinsics.areEqual(it2.getId(), id)) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
            }
            commit((List) destination$iv$iv2);
            Result.Companion companion4 = Result.INSTANCE;
            return Result.m13175constructorimpl(remember(new Function1() { // from class: com.mibot.core.memory.MemoryStore$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MemoryStore.forget_IoAF18A$lambda$14$lambda$13(before, (String) obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Change.Forgot forget_IoAF18A$lambda$14$lambda$13(MemoryItem $before, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new Change.Forgot($before, it);
    }

    public final boolean undo(String token) {
        List<MemoryItem> listPlus;
        Object next;
        Intrinsics.checkNotNullParameter(token, "token");
        synchronized (this.lock) {
            int i = 0;
            Change change = this.undos.get(token);
            if (change == null) {
                return false;
            }
            Iterable iterable = (List) this._items.getValue();
            if (change instanceof Change.Added) {
                Iterable $this$filter$iv = iterable;
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    int i2 = i;
                    if (!Intrinsics.areEqual(((MemoryItem) element$iv$iv).getId(), ((Change.Added) change).getItem().getId())) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                    i = i2;
                }
                listPlus = (List) destination$iv$iv;
            } else if (change instanceof Change.Updated) {
                Iterator<T> it = iterable.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((MemoryItem) next).getId(), ((Change.Updated) change).getItem().getId()));
                MemoryItem now = (MemoryItem) next;
                if (now == null || !Intrinsics.areEqual(now.getContent(), ((Change.Updated) change).getItem().getContent()) || !Intrinsics.areEqual(now.getKeywords(), ((Change.Updated) change).getItem().getKeywords()) || !Intrinsics.areEqual(now.getSource(), ((Change.Updated) change).getItem().getSource())) {
                    return false;
                }
                MemoryItem before = ((Change.Updated) change).getBefore();
                int useCount = now.getUseCount();
                MemoryItem restored = before.copy((4063 & 1) != 0 ? before.id : null, (4063 & 2) != 0 ? before.kind : null, (4063 & 4) != 0 ? before.content : null, (4063 & 8) != 0 ? before.keywords : null, (4063 & 16) != 0 ? before.source : null, (4063 & 32) != 0 ? before.status : null, (4063 & 64) != 0 ? before.pinned : now.getPinned(), (4063 & 128) != 0 ? before.createdAt : 0L, (4063 & 256) != 0 ? before.updatedAt : 0L, (4063 & 512) != 0 ? before.lastUsedAt : now.getLastUsedAt(), (4063 & 1024) != 0 ? before.useCount : useCount, (4063 & 2048) != 0 ? before.replaces : null);
                Iterable $this$map$iv = iterable;
                Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    MemoryItem it2 = (MemoryItem) item$iv$iv;
                    MemoryItem now2 = now;
                    Iterable $this$map$iv2 = $this$map$iv;
                    if (Intrinsics.areEqual(it2.getId(), restored.getId())) {
                        it2 = restored;
                    }
                    destination$iv$iv2.add(it2);
                    now = now2;
                    $this$map$iv = $this$map$iv2;
                }
                listPlus = (List) destination$iv$iv2;
            } else {
                if (!(change instanceof Change.Forgot)) {
                    throw new NoWhenBranchMatchedException();
                }
                Iterable $this$filter$iv2 = iterable;
                Collection destination$iv$iv3 = new ArrayList();
                for (Object element$iv$iv2 : $this$filter$iv2) {
                    if (!Intrinsics.areEqual(((MemoryItem) element$iv$iv2).getId(), ((Change.Forgot) change).getBefore().getId())) {
                        destination$iv$iv3.add(element$iv$iv2);
                    }
                }
                listPlus = CollectionsKt.plus((Collection<? extends MemoryItem>) destination$iv$iv3, ((Change.Forgot) change).getBefore());
            }
            commit(listPlus);
            this.undos.remove(token);
            return true;
        }
    }

    public final boolean approve(String id) {
        boolean z;
        Intrinsics.checkNotNullParameter(id, "id");
        synchronized (this.lock) {
            if (!this.loaded) {
                return false;
            }
            Iterable iterable = (List) this._items.getValue();
            Iterable $this$none$iv = iterable;
            if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                Iterator it = $this$none$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        MemoryItem it2 = (MemoryItem) element$iv;
                        if (Intrinsics.areEqual(it2.getId(), id) && it2.getStatus() == MemoryStatus.pending) {
                            z = false;
                            break;
                        }
                    } else {
                        z = true;
                        break;
                    }
                }
            } else {
                z = true;
            }
            if (z) {
                return false;
            }
            Iterable $this$map$iv = iterable;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                MemoryItem it3 = (MemoryItem) item$iv$iv;
                destination$iv$iv.add(Intrinsics.areEqual(it3.getId(), id) ? it3.copy((4063 & 1) != 0 ? it3.id : null, (4063 & 2) != 0 ? it3.kind : null, (4063 & 4) != 0 ? it3.content : null, (4063 & 8) != 0 ? it3.keywords : null, (4063 & 16) != 0 ? it3.source : null, (4063 & 32) != 0 ? it3.status : MemoryStatus.active, (4063 & 64) != 0 ? it3.pinned : false, (4063 & 128) != 0 ? it3.createdAt : 0L, (4063 & 256) != 0 ? it3.updatedAt : 0L, (4063 & 512) != 0 ? it3.lastUsedAt : null, (4063 & 1024) != 0 ? it3.useCount : 0, (4063 & 2048) != 0 ? it3.replaces : null) : it3);
            }
            commit((List) destination$iv$iv);
            return true;
        }
    }

    public final void setPinned(String id, boolean pinned) {
        Intrinsics.checkNotNullParameter(id, "id");
        synchronized (this.lock) {
            if (this.loaded) {
                Iterable iterable = (List) this._items.getValue();
                Iterable $this$none$iv = iterable;
                boolean z = true;
                if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                    for (Object element$iv : $this$none$iv) {
                        if (Intrinsics.areEqual(((MemoryItem) element$iv).getId(), id)) {
                            z = false;
                            break;
                        }
                    }
                }
                if (z) {
                    return;
                }
                Iterable $this$map$iv = iterable;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    MemoryItem it = (MemoryItem) item$iv$iv;
                    destination$iv$iv.add(Intrinsics.areEqual(it.getId(), id) ? it.copy((4063 & 1) != 0 ? it.id : null, (4063 & 2) != 0 ? it.kind : null, (4063 & 4) != 0 ? it.content : null, (4063 & 8) != 0 ? it.keywords : null, (4063 & 16) != 0 ? it.source : null, (4063 & 32) != 0 ? it.status : null, (4063 & 64) != 0 ? it.pinned : pinned, (4063 & 128) != 0 ? it.createdAt : 0L, (4063 & 256) != 0 ? it.updatedAt : 0L, (4063 & 512) != 0 ? it.lastUsedAt : null, (4063 & 1024) != 0 ? it.useCount : 0, (4063 & 2048) != 0 ? it.replaces : null) : it);
                }
                commit((List) destination$iv$iv);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void markUsed(List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        synchronized (this.lock) {
            if (!ids.isEmpty() && this.loaded) {
                Set set = CollectionsKt.toSet(ids);
                long now = this.clock.invoke().longValue();
                Iterable $this$map$iv = this._items.getValue();
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    MemoryItem it = (MemoryItem) item$iv$iv;
                    destination$iv$iv.add(set.contains(it.getId()) ? it.copy((4063 & 1) != 0 ? it.id : null, (4063 & 2) != 0 ? it.kind : null, (4063 & 4) != 0 ? it.content : null, (4063 & 8) != 0 ? it.keywords : null, (4063 & 16) != 0 ? it.source : null, (4063 & 32) != 0 ? it.status : null, (4063 & 64) != 0 ? it.pinned : false, (4063 & 128) != 0 ? it.createdAt : 0L, (4063 & 256) != 0 ? it.updatedAt : 0L, (4063 & 512) != 0 ? it.lastUsedAt : Long.valueOf(now), (4063 & 1024) != 0 ? it.useCount : it.getUseCount() + 1, (4063 & 2048) != 0 ? it.replaces : null) : it);
                }
                commit((List) destination$iv$iv);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void clearAll() {
        synchronized (this.lock) {
            this.undos.clear();
            this.loaded = true;
            commit(CollectionsKt.emptyList());
            Unit unit = Unit.INSTANCE;
        }
    }

    private final MemoryRejected check(String content, List<String> keywords, MemorySource source) {
        boolean z = true;
        if ((content.length() == 0) || content.length() > 200) {
            return new MemoryRejected("too_long");
        }
        Iterable texts = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOf(content), (Iterable) keywords), (Iterable) CollectionsKt.listOfNotNull(source.getQuote()));
        Iterable $this$any$iv = texts;
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            z = false;
        } else {
            for (Object element$iv : $this$any$iv) {
                String it = (String) element$iv;
                if (SensitiveFilter.INSTANCE.hit(it) != null) {
                }
            }
            z = false;
        }
        if (z) {
            return new MemoryRejected("sensitive");
        }
        return null;
    }

    private final String clean(String content) {
        return WHITESPACE.replace(StringsKt.trim((CharSequence) content).toString(), StringUtils.SPACE);
    }

    private final List<String> cleanKeywords(List<String> keywords) {
        List<String> $this$map$iv = keywords;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String p0 = (String) item$iv$iv;
            destination$iv$iv.add(clean(p0));
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (it.length() > 0) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        return CollectionsKt.take(CollectionsKt.distinct((List) destination$iv$iv2), 8);
    }

    private final void commit(List<MemoryItem> next) {
        if (!this.loaded) {
            throw new IllegalStateException("memory not loaded".toString());
        }
        this.persistence.save(next);
        this._items.setValue(next);
    }

    private final <C extends Change> C remember(Function1<? super String, ? extends C> make) {
        C cInvoke = make.invoke(this.ids.invoke());
        this.undos.put(cInvoke.getUndoToken(), cInvoke);
        while (this.undos.size() > 50) {
            LinkedHashMap<String, Change> linkedHashMap = this.undos;
            Set<String> setKeySet = this.undos.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            linkedHashMap.remove(CollectionsKt.first(setKeySet));
        }
        return cInvoke;
    }
}
