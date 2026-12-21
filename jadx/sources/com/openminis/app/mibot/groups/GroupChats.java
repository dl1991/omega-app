package com.openminis.app.mibot.groups;

import android.content.Context;
import com.mibot.cap.web.WebDownloads;
import com.openminis.app.MinisApp;
import com.openminis.app.data.model.SubAgentDefinition;
import com.openminis.app.data.repository.ProviderRepository;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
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

/* JADX INFO: compiled from: GroupChats.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes18.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0018J\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0017\u001a\u00020\u0018J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001bJ\u001e\u0010\u001f\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\nJ\u000e\u0010#\u001a\u00020 2\u0006\u0010!\u001a\u00020\nJ\u0016\u0010$\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\nR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000e0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R \u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00140\rX\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00140\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012¨\u0006%"}, d2 = {"Lcom/openminis/app/mibot/groups/GroupChats;", "", "<init>", "()V", "store", "Lcom/openminis/app/mibot/groups/GroupChatStore;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "jobs", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lkotlinx/coroutines/Job;", "_running", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", WebDownloads.RUNNING, "Lkotlinx/coroutines/flow/StateFlow;", "getRunning", "()Lkotlinx/coroutines/flow/StateFlow;", "_notes", "", "notes", "getNotes", "context", "Landroid/content/Context;", "roster", "", "Lcom/openminis/app/data/model/SubAgentDefinition;", "asGroupBot", "Lcom/openminis/app/mibot/groups/GroupBot;", "def", "send", "", "groupId", "text", "stop", "delete", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GroupChats {
    private static volatile GroupChatStore store;
    public static final GroupChats INSTANCE = new GroupChats();
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
    private static final ConcurrentHashMap<String, Job> jobs = new ConcurrentHashMap<>();
    private static final MutableStateFlow<Set<String>> _running = StateFlowKt.MutableStateFlow(SetsKt.emptySet());
    private static final StateFlow<Set<String>> running = FlowKt.asStateFlow(_running);
    private static final MutableStateFlow<Map<String, String>> _notes = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
    private static final StateFlow<Map<String, String>> notes = FlowKt.asStateFlow(_notes);
    public static final int $stable = 8;

    private GroupChats() {
    }

    public final StateFlow<Set<String>> getRunning() {
        return running;
    }

    public final StateFlow<Map<String, String>> getNotes() {
        return notes;
    }

    public final GroupChatStore store(Context context) {
        GroupChatStore it;
        Intrinsics.checkNotNullParameter(context, "context");
        GroupChatStore groupChatStore = store;
        if (groupChatStore == null) {
            synchronized (this) {
                it = store;
                if (it == null) {
                    it = new GroupChatStore(new File(context.getApplicationContext().getFilesDir(), "groups"));
                    store = it;
                }
            }
            return it;
        }
        return groupChatStore;
    }

    public final List<SubAgentDefinition> roster(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        MinisApp applicationContext = context.getApplicationContext();
        MinisApp app = applicationContext instanceof MinisApp ? applicationContext : null;
        if (app == null) {
            return CollectionsKt.emptyList();
        }
        ProviderRepository providerRepositoryOrNull = app.getProviderRepositoryOrNull();
        List<SubAgentDefinition> subAgents = providerRepositoryOrNull != null ? providerRepositoryOrNull.getSubAgents() : null;
        return subAgents == null ? CollectionsKt.emptyList() : subAgents;
    }

    public final GroupBot asGroupBot(Context context, SubAgentDefinition def) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(def, "def");
        String label = def.displayName(context);
        return new GroupBot(def.getId(), label, def.displayDescription(context), !Intrinsics.areEqual(label, def.getName()) ? CollectionsKt.listOf(def.getName()) : CollectionsKt.emptyList());
    }

    public final void send(Context context, String groupId, String text) {
        Object prevValue$iv;
        Map it;
        Object prevValue$iv2;
        Set it2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(text, "text");
        String body = StringsKt.trim(text).toString();
        if (body.length() == 0) {
            return;
        }
        Job job = jobs.get(groupId);
        if (job != null && job.isActive()) {
            return;
        }
        Context app = context.getApplicationContext();
        Intrinsics.checkNotNull(app);
        GroupChatStore st = store(app);
        if (GroupChatStore.append$default(st, groupId, CollectionsKt.listOf(new GroupMessage((String) null, GroupMessage.ROLE_USER, (String) null, (String) null, body, System.currentTimeMillis(), false, 77, (DefaultConstructorMarker) null)), 0L, 4, null) == null) {
            return;
        }
        MutableStateFlow<Map<String, String>> mutableStateFlow = _notes;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            it = (Map) prevValue$iv;
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, MapsKt.minus(it, groupId)));
        MutableStateFlow<Set<String>> mutableStateFlow2 = _running;
        do {
            prevValue$iv2 = mutableStateFlow2.getValue();
            it2 = (Set) prevValue$iv2;
        } while (!mutableStateFlow2.compareAndSet(prevValue$iv2, SetsKt.plus(it2, groupId)));
        Job job2 = BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new GroupChats$send$job$1(st, groupId, app, null), 3, (Object) null);
        jobs.put(groupId, job2);
    }

    public final void stop(String groupId) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Job job = jobs.get(groupId);
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    public final void delete(Context context, String groupId) {
        Object prevValue$iv;
        Map it;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        stop(groupId);
        store(context).delete(groupId);
        MutableStateFlow<Map<String, String>> mutableStateFlow = _notes;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            it = (Map) prevValue$iv;
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, MapsKt.minus(it, groupId)));
    }
}
