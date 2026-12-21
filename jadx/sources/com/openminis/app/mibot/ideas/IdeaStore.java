package com.openminis.app.mibot.ideas;

import com.mibot.cap.phone.shell.MainScreenWatch;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: IdeaStore.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\n\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\u0013J.\u0010\u0014\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001bJ7\u0010\u001c\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u001b¢\u0006\u0002\u0010\u001dJ\u0018\u0010\u001e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010 \u001a\u00020\u0003H\u0002J\u000e\u0010!\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002J\u0016\u0010\"\u001a\u00020\u00102\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006%"}, d2 = {"Lcom/openminis/app/mibot/ideas/IdeaStore;", "", "dir", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "lock", "_ideas", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/openminis/app/mibot/ideas/Idea;", "ideas", "Lkotlinx/coroutines/flow/StateFlow;", "getIdeas", "()Lkotlinx/coroutines/flow/StateFlow;", "refresh", "", "get", "id", "", "add", "text", "color", "", "pinned", "", MainScreenWatch.KEY_NOW, "", "update", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;J)Lcom/openminis/app/mibot/ideas/Idea;", "setPinned", "delete", "file", "read", "write", "list", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IdeaStore {
    public static final int COLOR_COUNT = 6;
    public static final String FILE_NAME = "ideas.json";
    public static final int MAX_TEXT = 4000;
    private final MutableStateFlow<List<Idea>> _ideas;
    private final File dir;
    private final StateFlow<List<Idea>> ideas;
    private final Object lock;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Json JSON = JsonKt.Json$default(null, new Function1() { // from class: com.openminis.app.mibot.ideas.IdeaStore$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return IdeaStore.JSON$lambda$12((JsonBuilder) obj);
        }
    }, 1, null);

    public IdeaStore(File dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        this.dir = dir;
        this.lock = new Object();
        this._ideas = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.ideas = FlowKt.asStateFlow(this._ideas);
        refresh();
    }

    public final StateFlow<List<Idea>> getIdeas() {
        return this.ideas;
    }

    public final void refresh() {
        synchronized (this.lock) {
            this._ideas.setValue(INSTANCE.ordered(read()));
            Unit unit = Unit.INSTANCE;
        }
    }

    public final Idea get(String id) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable $this$firstOrNull$iv = this._ideas.getValue();
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            Idea it2 = (Idea) element$iv;
            if (Intrinsics.areEqual(it2.getId(), id)) {
                return (Idea) element$iv;
            }
        }
        element$iv = null;
        return (Idea) element$iv;
    }

    public static /* synthetic */ Idea add$default(IdeaStore ideaStore, String str, int i, boolean z, long j, int i2, Object obj) {
        int i3 = (i2 & 2) != 0 ? 0 : i;
        boolean z2 = (i2 & 4) != 0 ? false : z;
        if ((i2 & 8) != 0) {
            j = System.currentTimeMillis();
        }
        return ideaStore.add(str, i3, z2, j);
    }

    public final Idea add(String text, int color, boolean pinned, long now) {
        Intrinsics.checkNotNullParameter(text, "text");
        String body = StringsKt.take(StringsKt.trim((CharSequence) text).toString(), 4000);
        if (body.length() == 0) {
            return null;
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Idea idea = new Idea(string, body, INSTANCE.clampColor(color), pinned, now);
        synchronized (this.lock) {
            write(CollectionsKt.plus((Collection<? extends Idea>) read(), idea));
            Unit unit = Unit.INSTANCE;
        }
        return idea;
    }

    public static /* synthetic */ Idea update$default(IdeaStore ideaStore, String str, String str2, Integer num, long j, int i, Object obj) {
        String str3 = (i & 2) != 0 ? null : str2;
        Integer num2 = (i & 4) != 0 ? null : num;
        if ((i & 8) != 0) {
            j = System.currentTimeMillis();
        }
        return ideaStore.update(str, str3, num2, j);
    }

    public final Idea update(String id, String text, Integer color, long now) {
        Object element$iv;
        int color2;
        String string;
        Intrinsics.checkNotNullParameter(id, "id");
        synchronized (this.lock) {
            int i = 0;
            Iterable iterable = read();
            Iterable $this$firstOrNull$iv = iterable;
            Iterator it = $this$firstOrNull$iv.iterator();
            do {
                if (!it.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it.next();
            } while (!Intrinsics.areEqual(((Idea) element$iv).getId(), id));
            Idea old = (Idea) element$iv;
            if (old == null) {
                return null;
            }
            String newText = (text == null || (string = StringsKt.trim((CharSequence) text).toString()) == null) ? null : StringsKt.take(string, 4000);
            if (newText != null) {
                if (newText.length() == 0) {
                    return null;
                }
            }
            String text2 = newText == null ? old.getText() : newText;
            if (color != null) {
                Companion companion = INSTANCE;
                int p0 = color.intValue();
                color2 = companion.clampColor(p0);
            } else {
                color2 = old.getColor();
            }
            Idea next = Idea.copy$default(old, null, text2, color2, false, now, 9, null);
            Iterable $this$map$iv = iterable;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                Idea it2 = (Idea) item$iv$iv;
                int i2 = i;
                if (Intrinsics.areEqual(it2.getId(), id)) {
                    it2 = next;
                }
                destination$iv$iv.add(it2);
                i = i2;
            }
            write((List) destination$iv$iv);
            return next;
        }
    }

    public final Idea setPinned(String id, boolean pinned) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(id, "id");
        synchronized (this.lock) {
            int i = 0;
            Iterable iterable = read();
            Iterable $this$firstOrNull$iv = iterable;
            Iterator it = $this$firstOrNull$iv.iterator();
            do {
                if (!it.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it.next();
            } while (!Intrinsics.areEqual(((Idea) element$iv).getId(), id));
            Idea old = (Idea) element$iv;
            if (old == null) {
                return null;
            }
            Idea next = Idea.copy$default(old, null, null, 0, pinned, 0L, 23, null);
            Iterable $this$map$iv = iterable;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                Idea it2 = (Idea) item$iv$iv;
                int i2 = i;
                if (Intrinsics.areEqual(it2.getId(), id)) {
                    it2 = next;
                }
                destination$iv$iv.add(it2);
                i = i2;
            }
            write((List) destination$iv$iv);
            return next;
        }
    }

    public final boolean delete(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        synchronized (this.lock) {
            List<Idea> list = read();
            List<Idea> $this$filterNot$iv = list;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterNot$iv) {
                Idea it = (Idea) element$iv$iv;
                if (!Intrinsics.areEqual(it.getId(), id)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            List next = (List) destination$iv$iv;
            if (next.size() == list.size()) {
                return false;
            }
            write(next);
            return true;
        }
    }

    private final File file() {
        return new File(this.dir, FILE_NAME);
    }

    private final List<Idea> read() {
        Object objM13175constructorimpl;
        File f = file();
        if (!f.isFile()) {
            return CollectionsKt.emptyList();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            IdeaStore ideaStore = this;
            objM13175constructorimpl = Result.m13175constructorimpl(((IdeaFile) JSON.decodeFromString(IdeaFile.INSTANCE.serializer(), FilesKt.readText$default(f, null, 1, null))).getIdeas());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = listEmptyList;
        }
        return (List) objM13175constructorimpl;
    }

    private final void write(List<Idea> list) {
        this.dir.mkdirs();
        File target = file();
        File tmp = new File(this.dir, "ideas.json.tmp");
        FilesKt.writeText$default(tmp, JSON.encodeToString(IdeaFile.INSTANCE.serializer(), new IdeaFile(0, list, 1, (DefaultConstructorMarker) null)), null, 2, null);
        if (!tmp.renameTo(target)) {
            target.delete();
            if (!tmp.renameTo(target)) {
                throw new IllegalStateException("could not write ideas.json".toString());
            }
        }
        this._ideas.setValue(INSTANCE.ordered(list));
    }

    /* JADX INFO: compiled from: IdeaStore.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007J\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/mibot/ideas/IdeaStore$Companion;", "", "<init>", "()V", "FILE_NAME", "", "COLOR_COUNT", "", "MAX_TEXT", "JSON", "Lkotlinx/serialization/json/Json;", "getJSON", "()Lkotlinx/serialization/json/Json;", "clampColor", "c", "ordered", "", "Lcom/openminis/app/mibot/ideas/Idea;", "l", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Json getJSON() {
            return IdeaStore.JSON;
        }

        public final int clampColor(int c) {
            if (c >= 0 && c < 6) {
                return c;
            }
            return 0;
        }

        public final List<Idea> ordered(List<Idea> l) {
            Intrinsics.checkNotNullParameter(l, "l");
            final Comparator comparator = new Comparator() { // from class: com.openminis.app.mibot.ideas.IdeaStore$Companion$ordered$$inlined$compareByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    Idea it = (Idea) t2;
                    Boolean boolValueOf = Boolean.valueOf(it.getPinned());
                    Idea it2 = (Idea) t;
                    return ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(it2.getPinned()));
                }
            };
            return CollectionsKt.sortedWith(l, new Comparator() { // from class: com.openminis.app.mibot.ideas.IdeaStore$Companion$ordered$$inlined$thenByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int previousCompare = comparator.compare(t, t2);
                    if (previousCompare != 0) {
                        return previousCompare;
                    }
                    Idea it = (Idea) t2;
                    Long lValueOf = Long.valueOf(it.getUpdatedAt());
                    Idea it2 = (Idea) t;
                    return ComparisonsKt.compareValues(lValueOf, Long.valueOf(it2.getUpdatedAt()));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit JSON$lambda$12(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        Json.setEncodeDefaults(true);
        return Unit.INSTANCE;
    }
}
