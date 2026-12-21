package com.openminis.app.mibot.groups;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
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
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: GroupChatStore.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0014J&\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\t2\b\b\u0002\u0010\u0018\u001a\u00020\u0019J(\u0010\u001a\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\t2\b\b\u0002\u0010\u0018\u001a\u00020\u0019J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001e\u001a\u00020\nJ\u000e\u0010\u001f\u001a\u00020 2\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0012H\u0002J\u0012\u0010#\u001a\u0004\u0018\u00010\u00122\u0006\u0010$\u001a\u00020\u0003H\u0002J\u0012\u0010%\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006'"}, d2 = {"Lcom/openminis/app/mibot/groups/GroupChatStore;", "", "dir", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "lock", "_groups", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/openminis/app/mibot/groups/GroupChat;", "groups", "Lkotlinx/coroutines/flow/StateFlow;", "getGroups", "()Lkotlinx/coroutines/flow/StateFlow;", "refresh", "", "load", "Lcom/openminis/app/mibot/groups/GroupChatFile;", "id", "", "create", ChatSearchUnits.TITLE, "memberBotIds", MainScreenWatch.KEY_NOW, "", "append", "messages", "Lcom/openminis/app/mibot/groups/GroupMessage;", "updateGroup", "group", "delete", "", "write", "f", "readFile", "file", "fileFor", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GroupChatStore {
    private final MutableStateFlow<List<GroupChat>> _groups;
    private final File dir;
    private final StateFlow<List<GroupChat>> groups;
    private final Object lock;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Regex ID_RE = new Regex("[A-Za-z0-9-]{1,64}");
    private static final Json JSON = JsonKt.Json$default(null, new Function1() { // from class: com.openminis.app.mibot.groups.GroupChatStore$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return GroupChatStore.JSON$lambda$12((JsonBuilder) obj);
        }
    }, 1, null);

    public GroupChatStore(File dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        this.dir = dir;
        this.lock = new Object();
        this._groups = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.groups = FlowKt.asStateFlow(this._groups);
        refresh();
    }

    public final StateFlow<List<GroupChat>> getGroups() {
        return this.groups;
    }

    public final void refresh() {
        synchronized (this.lock) {
            int i = 0;
            MutableStateFlow<List<GroupChat>> mutableStateFlow = this._groups;
            File[] fileArrListFiles = this.dir.listFiles(new FileFilter() { // from class: com.openminis.app.mibot.groups.GroupChatStore$$ExternalSyntheticLambda1
                @Override // java.io.FileFilter
                public final boolean accept(File file) {
                    return GroupChatStore.refresh$lambda$3$lambda$0(file);
                }
            });
            int i2 = 0;
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
            Collection destination$iv$iv = new ArrayList();
            File[] fileArr = fileArrListFiles;
            int length = fileArr.length;
            while (i2 < length) {
                File file = fileArr[i2];
                Intrinsics.checkNotNull(file);
                int i3 = i;
                GroupChatFile file2 = readFile(file);
                GroupChat group = file2 != null ? file2.getGroup() : null;
                if (group != null) {
                    destination$iv$iv.add(group);
                }
                i2++;
                i = i3;
            }
            Iterable $this$sortedByDescending$iv = (List) destination$iv$iv;
            mutableStateFlow.setValue(CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.openminis.app.mibot.groups.GroupChatStore$refresh$lambda$3$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    GroupChat it = (GroupChat) t2;
                    GroupChat it2 = (GroupChat) t;
                    return ComparisonsKt.compareValues(Long.valueOf(it.getUpdatedAt()), Long.valueOf(it2.getUpdatedAt()));
                }
            }));
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean refresh$lambda$3$lambda$0(File f) {
        if (!f.isFile()) {
            return false;
        }
        String name = f.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return StringsKt.endsWith$default(name, ".json", false, 2, (Object) null);
    }

    public final GroupChatFile load(String id) {
        GroupChatFile file;
        Intrinsics.checkNotNullParameter(id, "id");
        synchronized (this.lock) {
            File p0 = fileFor(id);
            file = p0 != null ? readFile(p0) : null;
        }
        return file;
    }

    public static /* synthetic */ GroupChat create$default(GroupChatStore groupChatStore, String str, List list, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = System.currentTimeMillis();
        }
        return groupChatStore.create(str, list, j);
    }

    public final GroupChat create(String title, List<String> memberBotIds, long now) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(memberBotIds, "memberBotIds");
        if (!(CollectionsKt.distinct(memberBotIds).size() >= 2)) {
            throw new IllegalArgumentException("a group needs at least 2 bots".toString());
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String string2 = StringsKt.trim((CharSequence) title).toString();
        if (StringsKt.isBlank(string2)) {
            string2 = "群聊";
        }
        GroupChat g = new GroupChat(string, StringsKt.take(string2, 60), CollectionsKt.distinct(memberBotIds), now, now, 0, 0, 96, (DefaultConstructorMarker) null);
        synchronized (this.lock) {
            write(new GroupChatFile(0, g, (List) null, 5, (DefaultConstructorMarker) null));
            Unit unit = Unit.INSTANCE;
        }
        return g;
    }

    public static /* synthetic */ GroupChatFile append$default(GroupChatStore groupChatStore, String str, List list, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = System.currentTimeMillis();
        }
        return groupChatStore.append(str, list, j);
    }

    public final GroupChatFile append(String id, List<GroupMessage> messages, long now) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(messages, "messages");
        synchronized (this.lock) {
            GroupChatFile cur = load(id);
            if (cur == null) {
                return null;
            }
            GroupChat group = cur.getGroup();
            GroupChatFile next = GroupChatFile.copy$default(cur, 0, group.copy((111 & 1) != 0 ? group.id : null, (111 & 2) != 0 ? group.title : null, (111 & 4) != 0 ? group.memberBotIds : null, (111 & 8) != 0 ? group.createdAt : 0L, (111 & 16) != 0 ? group.updatedAt : now, (111 & 32) != 0 ? group.maxRounds : 0, (111 & 64) != 0 ? group.tokenBudget : 0), CollectionsKt.plus((Collection) cur.getMessages(), (Iterable) messages), 1, null);
            write(next);
            return next;
        }
    }

    public final GroupChatFile updateGroup(GroupChat group) {
        Intrinsics.checkNotNullParameter(group, "group");
        synchronized (this.lock) {
            GroupChatFile cur = load(group.getId());
            if (cur == null) {
                return null;
            }
            GroupChatFile next = GroupChatFile.copy$default(cur, 0, group.copy((111 & 1) != 0 ? group.id : cur.getGroup().getId(), (111 & 2) != 0 ? group.title : null, (111 & 4) != 0 ? group.memberBotIds : null, (111 & 8) != 0 ? group.createdAt : cur.getGroup().getCreatedAt(), (111 & 16) != 0 ? group.updatedAt : 0L, (111 & 32) != 0 ? group.maxRounds : 0, (111 & 64) != 0 ? group.tokenBudget : 0), null, 5, null);
            write(next);
            return next;
        }
    }

    public final boolean delete(String id) {
        boolean z;
        Intrinsics.checkNotNullParameter(id, "id");
        synchronized (this.lock) {
            File fileFileFor = fileFor(id);
            boolean z2 = false;
            if (fileFileFor != null && fileFileFor.delete()) {
                z2 = true;
            }
            z = z2;
            refresh();
        }
        return z;
    }

    private final void write(GroupChatFile f) {
        File target = fileFor(f.getGroup().getId());
        if (target == null) {
            throw new IllegalStateException("bad group id".toString());
        }
        this.dir.mkdirs();
        File tmp = new File(this.dir, target.getName() + ".tmp");
        FilesKt.writeText$default(tmp, JSON.encodeToString(GroupChatFile.INSTANCE.serializer(), f), null, 2, null);
        if (!tmp.renameTo(target)) {
            target.delete();
            if (!tmp.renameTo(target)) {
                throw new IllegalStateException(("could not write " + target.getName()).toString());
            }
        }
        refresh();
    }

    private final GroupChatFile readFile(File file) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            GroupChatStore groupChatStore = this;
            objM13175constructorimpl = Result.m13175constructorimpl((GroupChatFile) JSON.decodeFromString(GroupChatFile.INSTANCE.serializer(), FilesKt.readText$default(file, null, 1, null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (GroupChatFile) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    private final File fileFor(String id) {
        if (ID_RE.matches(id)) {
            return new File(this.dir, id + ".json");
        }
        return null;
    }

    /* JADX INFO: compiled from: GroupChatStore.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/mibot/groups/GroupChatStore$Companion;", "", "<init>", "()V", "ID_RE", "Lkotlin/text/Regex;", "JSON", "Lkotlinx/serialization/json/Json;", "getJSON", "()Lkotlinx/serialization/json/Json;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Json getJSON() {
            return GroupChatStore.JSON;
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
