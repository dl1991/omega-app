package com.openminis.app.ui.chat;

import androidx.core.app.NotificationCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.core.knowledge.AppKnowledgeDrafter;
import com.openminis.app.provider.ToolPairing;
import com.openminis.app.scheduled.ScriptedToolTurn;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: StopLateGuard.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u001e\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002#$B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0012\u0010\b\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002J8\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u0012J(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\fJ.\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00052\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007J(\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00100\f2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100 J\"\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00130\f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00130\f2\u0006\u0010\u0019\u001a\u00020\u0010¨\u0006%"}, d2 = {"Lcom/openminis/app/ui/chat/InFlightToolHeal;", "", "<init>", "()V", "isInFlight", "", NotificationCompat.CATEGORY_STATUS, "Lcom/openminis/app/ui/chat/ToolBlockStatus;", "isTerminal", "sweep", "Lcom/openminis/app/ui/chat/InFlightToolHeal$Healed;", "messages", "", "Lcom/openminis/app/ui/chat/ChatMessage;", "keep", "", "", "ownLifecycle", "Lkotlin/Function1;", "Lcom/openminis/app/ui/chat/AssistantBlock;", "mergeOverlayBlocks", "canonical", "overlay", "stopAction", "Lcom/openminis/app/ui/chat/InFlightToolHeal$StopAction;", "blockId", "isStreaming", "liveBlocks", "blockStatus", "appendableCancelResults", "rowsParts", "toolUseIds", "", "cancelBlock", "blocks", "Healed", "StopAction", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InFlightToolHeal {
    public static final int $stable = 0;
    public static final InFlightToolHeal INSTANCE = new InFlightToolHeal();

    private InFlightToolHeal() {
    }

    public final boolean isInFlight(ToolBlockStatus status) {
        return status == ToolBlockStatus.RUNNING || status == ToolBlockStatus.STREAMING || status == ToolBlockStatus.PENDING;
    }

    private final boolean isTerminal(ToolBlockStatus status) {
        return (status == null || isInFlight(status)) ? false : true;
    }

    /* JADX INFO: compiled from: StopLateGuard.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u001e\u0010\u0005\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J!\u0010\u0012\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\tHÆ\u0003JE\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032 \b\u0002\u0010\u0005\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\tHÖ\u0001J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR)\u0010\u0005\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/ui/chat/InFlightToolHeal$Healed;", "", "messages", "", "Lcom/openminis/app/ui/chat/ChatMessage;", "toolUses", "Lkotlin/Triple;", "", "blockCount", "", "<init>", "(Ljava/util/List;Ljava/util/List;I)V", "getMessages", "()Ljava/util/List;", "getToolUses", "getBlockCount", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Healed {
        public static final int $stable = 8;
        private final int blockCount;
        private final List<ChatMessage> messages;
        private final List<Triple<String, String, String>> toolUses;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Healed copy$default(Healed healed, List list, List list2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = healed.messages;
            }
            if ((i2 & 2) != 0) {
                list2 = healed.toolUses;
            }
            if ((i2 & 4) != 0) {
                i = healed.blockCount;
            }
            return healed.copy(list, list2, i);
        }

        public final List<ChatMessage> component1() {
            return this.messages;
        }

        public final List<Triple<String, String, String>> component2() {
            return this.toolUses;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getBlockCount() {
            return this.blockCount;
        }

        public final Healed copy(List<ChatMessage> messages, List<Triple<String, String, String>> toolUses, int blockCount) {
            Intrinsics.checkNotNullParameter(messages, "messages");
            Intrinsics.checkNotNullParameter(toolUses, "toolUses");
            return new Healed(messages, toolUses, blockCount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Healed)) {
                return false;
            }
            Healed healed = (Healed) other;
            return Intrinsics.areEqual(this.messages, healed.messages) && Intrinsics.areEqual(this.toolUses, healed.toolUses) && this.blockCount == healed.blockCount;
        }

        public int hashCode() {
            return (((this.messages.hashCode() * 31) + this.toolUses.hashCode()) * 31) + Integer.hashCode(this.blockCount);
        }

        public String toString() {
            return "Healed(messages=" + this.messages + ", toolUses=" + this.toolUses + ", blockCount=" + this.blockCount + ")";
        }

        public Healed(List<ChatMessage> messages, List<Triple<String, String, String>> toolUses, int blockCount) {
            Intrinsics.checkNotNullParameter(messages, "messages");
            Intrinsics.checkNotNullParameter(toolUses, "toolUses");
            this.messages = messages;
            this.toolUses = toolUses;
            this.blockCount = blockCount;
        }

        public final List<ChatMessage> getMessages() {
            return this.messages;
        }

        public final List<Triple<String, String, String>> getToolUses() {
            return this.toolUses;
        }

        public final int getBlockCount() {
            return this.blockCount;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Healed sweep$default(InFlightToolHeal inFlightToolHeal, List list, Set set, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = new Function1() { // from class: com.openminis.app.ui.chat.InFlightToolHeal$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(InFlightToolHeal.sweep$lambda$0((AssistantBlock) obj2));
                }
            };
        }
        return inFlightToolHeal.sweep(list, set, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean sweep$lambda$0(AssistantBlock it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return false;
    }

    public final Healed sweep(List<ChatMessage> messages, Set<String> keep, Function1<? super AssistantBlock, Boolean> ownLifecycle) {
        AssistantBlock assistantBlockCopy;
        keep = keep;
        ownLifecycle = ownLifecycle;
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(keep, "keep");
        Intrinsics.checkNotNullParameter(ownLifecycle, "ownLifecycle");
        List<ChatMessage> mutableList = null;
        List toolUses = new ArrayList();
        int blocks = 0;
        Iterator it = messages.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i;
            boolean z = true;
            int i3 = i + 1;
            ChatMessage m = (ChatMessage) it.next();
            if (Intrinsics.areEqual(m.getRole(), "assistant") && !keep.contains(m.getId())) {
                Iterable $this$none$iv = m.getToolBlocks();
                if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                    for (Object element$iv : $this$none$iv) {
                        AssistantBlock it2 = (AssistantBlock) element$iv;
                        if (sweep$stale(ownLifecycle, it2)) {
                            z = false;
                            break;
                        }
                    }
                }
                if (!z) {
                    Iterable $this$map$iv = m.getToolBlocks();
                    Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        AssistantBlock b = (AssistantBlock) item$iv$iv;
                        if (sweep$stale(ownLifecycle, b)) {
                            int blocks2 = blocks + 1;
                            if (Intrinsics.areEqual(b.getKind(), ScriptedToolTurn.STOP_REASON)) {
                                toolUses.add(new Triple(m.getId(), b.getId(), b.getToolName()));
                            }
                            assistantBlockCopy = b.copy((4083 & 1) != 0 ? b.id : null, (4083 & 2) != 0 ? b.kind : null, (4083 & 4) != 0 ? b.content : null, (4083 & 8) != 0 ? b.toolStatus : ToolBlockStatus.CANCELLED, (4083 & 16) != 0 ? b.toolTitle : null, (4083 & 32) != 0 ? b.toolName : null, (4083 & 64) != 0 ? b.toolArgs : null, (4083 & 128) != 0 ? b.durationMs : 0L, (4083 & 256) != 0 ? b.startTimeMs : 0L, (4083 & 512) != 0 ? b.browserURL : null, (4083 & 1024) != 0 ? b.imageFilePath : null, (4083 & 2048) != 0 ? b.thoughtSignature : null);
                            blocks = blocks2;
                        } else {
                            assistantBlockCopy = b;
                            it = it;
                            $this$map$iv = $this$map$iv;
                            i3 = i3;
                        }
                        destination$iv$iv.add(assistantBlockCopy);
                        ownLifecycle = ownLifecycle;
                        $this$map$iv = $this$map$iv;
                        it = it;
                        i3 = i3;
                    }
                    Iterator it3 = it;
                    int i4 = i3;
                    List fixed = (List) destination$iv$iv;
                    if (mutableList == null) {
                        mutableList = CollectionsKt.toMutableList((Collection) messages);
                    }
                    mutableList.set(i2, m.copy((122879 & 1) != 0 ? m.id : null, (122879 & 2) != 0 ? m.role : null, (122879 & 4) != 0 ? m.content : null, (122879 & 8) != 0 ? m.isStreaming : false, (122879 & 16) != 0 ? m.isAwaitingModelResponse : false, (122879 & 32) != 0 ? m.imageUris : null, (122879 & 64) != 0 ? m.attachmentNames : null, (122879 & 128) != 0 ? m.attachmentUris : null, (122879 & 256) != 0 ? m.toolBlocks : fixed, (122879 & 512) != 0 ? m.thinkingLevel : null, (122879 & 1024) != 0 ? m.error : null, (122879 & 2048) != 0 ? m.isQueued : false, (122879 & 4096) != 0 ? m.queuedPromptId : null, (122879 & 8192) != 0 ? m.isCompactedHistory : false, (122879 & 16384) != 0 ? m.sourceDbIds : null, (122879 & 32768) != 0 ? m.tokenUsage : null, (122879 & 65536) != 0 ? m.completedAt : null));
                    it = it3;
                    i = i4;
                }
            }
            it = it;
            i = i3;
        }
        return new Healed(mutableList == null ? messages : mutableList, toolUses, blocks);
    }

    private static final boolean sweep$stale(Function1<? super AssistantBlock, Boolean> function1, AssistantBlock b) {
        return INSTANCE.isInFlight(b.getToolStatus()) && !function1.invoke(b).booleanValue();
    }

    public final List<AssistantBlock> mergeOverlayBlocks(List<AssistantBlock> canonical, List<AssistantBlock> overlay) {
        Intrinsics.checkNotNullParameter(canonical, "canonical");
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        if (canonical.isEmpty()) {
            return overlay;
        }
        HashMap done = new HashMap();
        for (AssistantBlock b : canonical) {
            if (isTerminal(b.getToolStatus())) {
                String id = b.getId();
                ToolBlockStatus toolStatus = b.getToolStatus();
                Intrinsics.checkNotNull(toolStatus);
                done.put(id, toolStatus);
            }
        }
        if (done.isEmpty()) {
            return overlay;
        }
        List<AssistantBlock> $this$map$iv = overlay;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            AssistantBlock b2 = (AssistantBlock) item$iv$iv;
            ToolBlockStatus kept = (ToolBlockStatus) done.get(b2.getId());
            destination$iv$iv.add((kept == null || !INSTANCE.isInFlight(b2.getToolStatus())) ? b2 : b2.copy((4083 & 1) != 0 ? b2.id : null, (4083 & 2) != 0 ? b2.kind : null, (4083 & 4) != 0 ? b2.content : null, (4083 & 8) != 0 ? b2.toolStatus : kept, (4083 & 16) != 0 ? b2.toolTitle : null, (4083 & 32) != 0 ? b2.toolName : null, (4083 & 64) != 0 ? b2.toolArgs : null, (4083 & 128) != 0 ? b2.durationMs : 0L, (4083 & 256) != 0 ? b2.startTimeMs : 0L, (4083 & 512) != 0 ? b2.browserURL : null, (4083 & 1024) != 0 ? b2.imageFilePath : null, (4083 & 2048) != 0 ? b2.thoughtSignature : null));
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: compiled from: StopLateGuard.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/ui/chat/InFlightToolHeal$StopAction;", "", "<init>", "(Ljava/lang/String;I)V", "STOP_TURN", "CANCEL_STALE_BLOCK", AppKnowledgeDrafter.NOTHING, "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum StopAction {
        STOP_TURN,
        CANCEL_STALE_BLOCK,
        NONE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<StopAction> getEntries() {
            return $ENTRIES;
        }
    }

    public final StopAction stopAction(String blockId, boolean isStreaming, List<AssistantBlock> liveBlocks, ToolBlockStatus blockStatus) {
        Intrinsics.checkNotNullParameter(blockId, "blockId");
        Intrinsics.checkNotNullParameter(liveBlocks, "liveBlocks");
        if (isStreaming) {
            List<AssistantBlock> $this$any$iv = liveBlocks;
            boolean z = false;
            if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                for (Object element$iv : $this$any$iv) {
                    AssistantBlock it = (AssistantBlock) element$iv;
                    if (Intrinsics.areEqual(it.getId(), blockId) && INSTANCE.isInFlight(it.getToolStatus())) {
                        z = true;
                        break;
                    }
                }
            }
            if (z) {
                return StopAction.STOP_TURN;
            }
        }
        return isInFlight(blockStatus) ? StopAction.CANCEL_STALE_BLOCK : StopAction.NONE;
    }

    public final Set<String> appendableCancelResults(List<String> rowsParts, Collection<String> toolUseIds) {
        Integer num;
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(rowsParts, "rowsParts");
        Intrinsics.checkNotNullParameter(toolUseIds, "toolUseIds");
        if (toolUseIds.isEmpty() || rowsParts.isEmpty()) {
            return SetsKt.emptySet();
        }
        HashSet answered = new HashSet();
        HashMap useRow = new HashMap();
        int i = 0;
        for (String json : rowsParts) {
            int row = i;
            int i2 = i + 1;
            try {
                Result.Companion companion = Result.INSTANCE;
                InFlightToolHeal inFlightToolHeal = this;
                objM13175constructorimpl = Result.m13175constructorimpl(new JSONArray(json));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            JSONArray arr = (JSONArray) objM13175constructorimpl;
            if (arr != null) {
                int length = arr.length();
                for (int i3 = 0; i3 < length; i3++) {
                    JSONObject part = arr.optJSONObject(i3);
                    if (part != null) {
                        JSONObject jSONObjectOptJSONObject = part.optJSONObject("value");
                        String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("toolUseId", "") : null;
                        String id = strOptString != null ? strOptString : "";
                        if (!(id.length() == 0)) {
                            String key = ToolPairing.INSTANCE.key(id);
                            String strOptString2 = part.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
                            if (Intrinsics.areEqual(strOptString2, "toolResult")) {
                                answered.add(key);
                            } else if (Intrinsics.areEqual(strOptString2, "toolUse")) {
                                useRow.put(key, Integer.valueOf(row));
                            }
                        }
                    }
                }
            }
            i = i2;
        }
        int last = CollectionsKt.getLastIndex(rowsParts);
        Collection<String> $this$filterTo$iv = toolUseIds;
        Collection destination$iv = new HashSet();
        for (Object element$iv : $this$filterTo$iv) {
            String key2 = ToolPairing.INSTANCE.key((String) element$iv);
            if ((answered.contains(key2) || (num = (Integer) useRow.get(key2)) == null || num.intValue() != last) ? false : true) {
                destination$iv.add(element$iv);
            }
        }
        return (Set) destination$iv;
    }

    public final List<AssistantBlock> cancelBlock(List<AssistantBlock> blocks, String blockId) {
        Intrinsics.checkNotNullParameter(blocks, "blocks");
        Intrinsics.checkNotNullParameter(blockId, "blockId");
        List<AssistantBlock> $this$none$iv = blocks;
        boolean z = true;
        if (!($this$none$iv instanceof Collection) || !$this$none$iv.isEmpty()) {
            for (Object element$iv : $this$none$iv) {
                AssistantBlock it = (AssistantBlock) element$iv;
                if (Intrinsics.areEqual(it.getId(), blockId) && INSTANCE.isInFlight(it.getToolStatus())) {
                    z = false;
                    break;
                }
            }
        }
        if (z) {
            return blocks;
        }
        List<AssistantBlock> $this$map$iv = blocks;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            AssistantBlock it2 = (AssistantBlock) item$iv$iv;
            destination$iv$iv.add((Intrinsics.areEqual(it2.getId(), blockId) && INSTANCE.isInFlight(it2.getToolStatus())) ? it2.copy((4083 & 1) != 0 ? it2.id : null, (4083 & 2) != 0 ? it2.kind : null, (4083 & 4) != 0 ? it2.content : null, (4083 & 8) != 0 ? it2.toolStatus : ToolBlockStatus.CANCELLED, (4083 & 16) != 0 ? it2.toolTitle : null, (4083 & 32) != 0 ? it2.toolName : null, (4083 & 64) != 0 ? it2.toolArgs : null, (4083 & 128) != 0 ? it2.durationMs : 0L, (4083 & 256) != 0 ? it2.startTimeMs : 0L, (4083 & 512) != 0 ? it2.browserURL : null, (4083 & 1024) != 0 ? it2.imageFilePath : null, (4083 & 2048) != 0 ? it2.thoughtSignature : null) : it2);
        }
        return (List) destination$iv$iv;
    }
}
