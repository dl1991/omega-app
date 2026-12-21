package com.openminis.app.ui.chat;

import com.mibot.core.uistate.UiStates;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: ToolFoldRows.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001:\u00014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\rJ\b\u0010'\u001a\u00020%H\u0002J\u000e\u0010(\u001a\u00020%2\u0006\u0010&\u001a\u00020\rJ\u0018\u0010)\u001a\u0004\u0018\u00010\r2\u0006\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020\rJ\u0016\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u001e2\u0006\u0010.\u001a\u00020/H\u0002J6\u00100\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\f\u00102\u001a\b\u0012\u0004\u0012\u00020/0\u001e2\f\u00103\u001a\b\u0012\u0004\u0012\u00020/0\u001eR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\nR$\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\u001e\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\r0\u001bj\b\u0012\u0004\u0012\u00020\r`\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010 \u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\"0!j\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\"`#X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/openminis/app/ui/chat/ToolFoldController;", "", "<init>", "()V", "_changes", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "changes", "Lkotlinx/coroutines/flow/StateFlow;", "getChanges", "()Lkotlinx/coroutines/flow/StateFlow;", "_expanded", "", "", UiStates.EXPANDED, "getExpanded", "value", "", "enabled", "getEnabled", "()Z", "setEnabled", "(Z)V", "browsing", "getBrowsing", "setBrowsing", "foldedOnce", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "shownRows", "", "Lcom/openminis/app/ui/chat/FlatChatItem;", "planCache", "Ljava/util/HashMap;", "Lcom/openminis/app/ui/chat/ToolFoldController$Cached;", "Lkotlin/collections/HashMap;", "toggle", "", "runKey", "bump", "expand", "runKeyContaining", "messageId", "blockId", "runsFor", "Lcom/openminis/app/ui/chat/ToolFoldPlanner$FoldedRun;", "message", "Lcom/openminis/app/ui/chat/ChatMessage;", "fold", "rows", "messages", "live", "Cached", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ToolFoldController {
    public static final int $stable = 8;
    private volatile boolean browsing;
    private volatile boolean enabled;
    private final MutableStateFlow<Integer> _changes = StateFlowKt.MutableStateFlow(0);
    private final StateFlow<Integer> changes = FlowKt.asStateFlow(this._changes);
    private final MutableStateFlow<Set<String>> _expanded = StateFlowKt.MutableStateFlow(SetsKt.emptySet());
    private final StateFlow<Set<String>> expanded = FlowKt.asStateFlow(this._expanded);
    private final HashSet<String> foldedOnce = new HashSet<>();
    private List<? extends FlatChatItem> shownRows = CollectionsKt.emptyList();
    private final HashMap<String, Cached> planCache = new HashMap<>();

    public final StateFlow<Integer> getChanges() {
        return this.changes;
    }

    public final StateFlow<Set<String>> getExpanded() {
        return this.expanded;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final void setEnabled(boolean value) {
        if (this.enabled != value) {
            this.enabled = value;
            bump();
        }
    }

    public final boolean getBrowsing() {
        return this.browsing;
    }

    public final void setBrowsing(boolean value) {
        if (this.browsing != value) {
            this.browsing = value;
            bump();
        }
    }

    /* JADX INFO: compiled from: ToolFoldRows.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/ui/chat/ToolFoldController$Cached;", "", "blocks", "", "Lcom/openminis/app/ui/chat/AssistantBlock;", "streaming", "", "runs", "Lcom/openminis/app/ui/chat/ToolFoldPlanner$FoldedRun;", "<init>", "(Ljava/util/List;ZLjava/util/List;)V", "getBlocks", "()Ljava/util/List;", "getStreaming", "()Z", "getRuns", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Cached {
        private final List<AssistantBlock> blocks;
        private final List<ToolFoldPlanner.FoldedRun> runs;
        private final boolean streaming;

        public Cached(List<AssistantBlock> blocks, boolean streaming, List<ToolFoldPlanner.FoldedRun> runs) {
            Intrinsics.checkNotNullParameter(blocks, "blocks");
            Intrinsics.checkNotNullParameter(runs, "runs");
            this.blocks = blocks;
            this.streaming = streaming;
            this.runs = runs;
        }

        public final List<AssistantBlock> getBlocks() {
            return this.blocks;
        }

        public final List<ToolFoldPlanner.FoldedRun> getRuns() {
            return this.runs;
        }

        public final boolean getStreaming() {
            return this.streaming;
        }
    }

    public final void toggle(String runKey) {
        Intrinsics.checkNotNullParameter(runKey, "runKey");
        MutableStateFlow<Set<String>> mutableStateFlow = this._expanded;
        Set<String> value = this._expanded.getValue();
        mutableStateFlow.setValue(value.contains(runKey) ? SetsKt.minus(value, runKey) : SetsKt.plus(value, runKey));
        bump();
    }

    private final void bump() {
        this._changes.setValue(Integer.valueOf(this._changes.getValue().intValue() + 1));
    }

    public final void expand(String runKey) {
        Intrinsics.checkNotNullParameter(runKey, "runKey");
        if (this._expanded.getValue().contains(runKey)) {
            return;
        }
        this._expanded.setValue(SetsKt.plus(this._expanded.getValue(), runKey));
        bump();
    }

    public final String runKeyContaining(String messageId, String blockId) {
        Iterable runs;
        Object element$iv;
        ToolFoldPlanner.FoldedRun it;
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(blockId, "blockId");
        Cached cached = this.planCache.get(messageId);
        if (cached == null || (runs = cached.getRuns()) == null) {
            return null;
        }
        Iterable $this$firstOrNull$iv = runs;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (ToolFoldPlanner.FoldedRun) element$iv;
        } while (!it.getMemberIds().contains(blockId));
        ToolFoldPlanner.FoldedRun foldedRun = (ToolFoldPlanner.FoldedRun) element$iv;
        if (foldedRun != null) {
            return foldedRun.getKey();
        }
        return null;
    }

    private final List<ToolFoldPlanner.FoldedRun> runsFor(ChatMessage message) {
        Cached c = this.planCache.get(message.getId());
        if (c != null && c.getBlocks() == message.getToolBlocks() && c.getStreaming() == message.isStreaming()) {
            return c.getRuns();
        }
        List<ToolFoldPlanner.FoldedRun> listFoldedRuns = ToolFoldPlanner.INSTANCE.foldedRuns(message);
        this.planCache.put(message.getId(), new Cached(message.getToolBlocks(), message.isStreaming(), listFoldedRuns));
        return listFoldedRuns;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<FlatChatItem> fold(List<? extends FlatChatItem> rows, List<ChatMessage> messages, List<ChatMessage> live) {
        Map liveById;
        Intrinsics.checkNotNullParameter(rows, "rows");
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(live, "live");
        if (!this.enabled) {
            this.shownRows = CollectionsKt.emptyList();
            return rows;
        }
        if (live.isEmpty()) {
            liveById = MapsKt.emptyMap();
        } else {
            List<ChatMessage> $this$associateBy$iv = live;
            int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
            Map destination$iv$iv = new LinkedHashMap(capacity$iv);
            for (Object element$iv$iv : $this$associateBy$iv) {
                ChatMessage it = (ChatMessage) element$iv$iv;
                destination$iv$iv.put(it.getId(), element$iv$iv);
            }
            liveById = destination$iv$iv;
        }
        HashMap accepted = new HashMap();
        final Ref.ObjectRef rowKeys = new Ref.ObjectRef();
        Iterator<ChatMessage> it2 = messages.iterator();
        while (it2.hasNext()) {
            ChatMessage m = it2.next();
            final ChatMessage message = (ChatMessage) liveById.get(m.getId());
            if (message == null) {
                message = m;
            }
            if (Intrinsics.areEqual(message.getRole(), "assistant") && message.getToolBlocks().size() >= 2) {
                List<ToolFoldPlanner.FoldedRun> listRunsFor = runsFor(message);
                if (!listRunsFor.isEmpty()) {
                    List<ToolFoldPlanner.FoldedRun> $this$filter$iv = listRunsFor;
                    Collection destination$iv$iv2 = new ArrayList();
                    for (Object element$iv$iv2 : $this$filter$iv) {
                        Map liveById2 = liveById;
                        final ToolFoldPlanner.FoldedRun run = (ToolFoldPlanner.FoldedRun) element$iv$iv2;
                        Iterator<ChatMessage> it3 = it2;
                        ChatMessage m2 = m;
                        List<ToolFoldPlanner.FoldedRun> list = listRunsFor;
                        Iterable $this$filter$iv2 = $this$filter$iv;
                        boolean held = ToolFoldPlanner.INSTANCE.holdsBack(this.browsing, this.foldedOnce.contains(run.getKey()), message.isStreaming(), new Function0() { // from class: com.openminis.app.ui.chat.ToolFoldController$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Boolean.valueOf(ToolFoldController.fold$lambda$6$lambda$5(rowKeys, this, message, run));
                            }
                        });
                        if (!held) {
                            this.foldedOnce.add(run.getKey());
                        }
                        if (!held) {
                            destination$iv$iv2.add(element$iv$iv2);
                        }
                        liveById = liveById2;
                        it2 = it3;
                        m = m2;
                        listRunsFor = list;
                        $this$filter$iv = $this$filter$iv2;
                    }
                    Map liveById3 = liveById;
                    Iterator<ChatMessage> it4 = it2;
                    ArrayList arrayList = (List) destination$iv$iv2;
                    if (!arrayList.isEmpty()) {
                        accepted.put(message.getId(), arrayList);
                    }
                    liveById = liveById3;
                    it2 = it4;
                }
            }
        }
        List<FlatChatItem> listApplyToolFolds = ToolFoldRowsKt.applyToolFolds(rows, accepted, this._expanded.getValue());
        this.shownRows = listApplyToolFolds;
        return listApplyToolFolds;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.util.HashSet] */
    public static final boolean fold$lambda$6$lambda$5(Ref.ObjectRef $rowKeys, ToolFoldController this$0, ChatMessage $message, ToolFoldPlanner.FoldedRun $run) {
        Set keys = (Set) $rowKeys.element;
        if (keys == null) {
            Iterable $this$mapTo$iv = this$0.shownRows;
            Collection destination$iv = new HashSet(this$0.shownRows.size());
            for (Object item$iv : $this$mapTo$iv) {
                FlatChatItem it = (FlatChatItem) item$iv;
                destination$iv.add(it.getKey());
            }
            $rowKeys.element = (HashSet) destination$iv;
            keys = (Set) destination$iv;
        }
        if (keys.contains("tool:" + $message.getId() + ":" + $run.getKey())) {
            if (!keys.contains("toolgroup:" + $message.getId() + ":" + $run.getKey())) {
                return true;
            }
        }
        return false;
    }
}
