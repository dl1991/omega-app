package com.openminis.app.ui.chat;

import com.openminis.app.data.model.AgentContentPart;
import com.openminis.app.tools.ToolExecutionResult;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Semaphore;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatViewModel$runAgentLoopBody$45$1$1", f = "ChatViewModel.kt", i = {0, 0, SendReturnMode.PREF_SEND, SendReturnMode.PREF_SEND, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 5, 5, 6, 6, 6, 6, 6, 6}, l = {13462, 20464, 13558, 13584, 13675, 13702, 13715}, m = "invokeSuspend", n = {"earlierWriters", "waitStart", "resultParts", "$this$withPermit$iv", "resultParts", "$this$withPermit$iv", "modelMessage", "resultParts", "$this$withPermit$iv", "truncationRepairTag", "args", "argsStr", "paramsMap", "resultParts", "$this$withPermit$iv", "resultParts", "$this$withPermit$iv", "resultParts", "$this$withPermit$iv", "truncationRepairTag", "args", "paramsMap", "isDelegation"}, s = {"L$0", "J$0", "L$0", "L$1", "L$0", "L$1", "L$7", "L$0", "L$1", "L$10", "L$11", "L$12", "L$13", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$7", "L$8", "L$9", "Z$0"})
final class ChatViewModel$runAgentLoopBody$45$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.ObjectRef<String> $accumulatedText;
    final /* synthetic */ List<AssistantBlock> $allToolBlocks;
    final /* synthetic */ JSONObject $args;
    final /* synthetic */ Ref.ObjectRef<String> $assistantId;
    final /* synthetic */ List<String> $batchNames;
    final /* synthetic */ String $id;
    final /* synthetic */ String $name;
    final /* synthetic */ int $slotIndex;
    final /* synthetic */ Job[] $slotJobs;
    final /* synthetic */ List<AgentContentPart>[] $slotResults;
    final /* synthetic */ Semaphore $slots;
    final /* synthetic */ Set<String> $titledTools;
    final /* synthetic */ Map<String, List<String>> $toolInputChunkRings;
    final /* synthetic */ int $turn;
    final /* synthetic */ long $turnGen;
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    boolean Z$0;
    int label;
    final /* synthetic */ ChatViewModel this$0;

    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ToolBlockStatus.values().length];
            try {
                iArr[ToolBlockStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ToolBlockStatus.TIMEOUT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ToolBlockStatus.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ToolBlockStatus.CANCELLED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatViewModel$runAgentLoopBody$45$1$1(int i, List<String> list, String str, Semaphore semaphore, List<AgentContentPart>[] listArr, Job[] jobArr, JSONObject jSONObject, Map<String, List<String>> map, String str2, ChatViewModel chatViewModel, List<AssistantBlock> list2, int i2, long j, Set<String> set, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2, Continuation<? super ChatViewModel$runAgentLoopBody$45$1$1> continuation) {
        super(2, continuation);
        this.$slotIndex = i;
        this.$batchNames = list;
        this.$name = str;
        this.$slots = semaphore;
        this.$slotResults = listArr;
        this.$slotJobs = jobArr;
        this.$args = jSONObject;
        this.$toolInputChunkRings = map;
        this.$id = str2;
        this.this$0 = chatViewModel;
        this.$allToolBlocks = list2;
        this.$turn = i2;
        this.$turnGen = j;
        this.$titledTools = set;
        this.$assistantId = objectRef;
        this.$accumulatedText = objectRef2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatViewModel$runAgentLoopBody$45$1$1(this.$slotIndex, this.$batchNames, this.$name, this.$slots, this.$slotResults, this.$slotJobs, this.$args, this.$toolInputChunkRings, this.$id, this.this$0, this.$allToolBlocks, this.$turn, this.$turnGen, this.$titledTools, this.$assistantId, this.$accumulatedText, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x02af  */
    /* JADX WARN: Code duplicated, block: B:38:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:40:0x02d6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:43:0x02f2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r38v0 */
    /* JADX WARN: Type inference failed for: r38v1 */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v103 */
    /* JADX WARN: Type inference failed for: r4v112 */
    /* JADX WARN: Type inference failed for: r4v137 */
    /* JADX WARN: Type inference failed for: r4v150 */
    /* JADX WARN: Type inference failed for: r4v151 */
    /* JADX WARN: Type inference failed for: r4v165 */
    /* JADX WARN: Type inference failed for: r4v167 */
    /* JADX WARN: Type inference failed for: r4v169 */
    /* JADX WARN: Type inference failed for: r4v171 */
    /* JADX WARN: Type inference failed for: r4v174 */
    /* JADX WARN: Type inference failed for: r4v192 */
    /* JADX WARN: Type inference failed for: r4v195 */
    /* JADX WARN: Type inference failed for: r4v196 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v58 */
    /* JADX WARN: Type inference failed for: r4v66 */
    /* JADX WARN: Type inference failed for: r4v78 */
    /* JADX WARN: Type inference failed for: r4v80 */
    /* JADX WARN: Type inference failed for: r4v81 */
    /* JADX WARN: Type inference failed for: r4v82 */
    /* JADX WARN: Type inference failed for: r4v83 */
    /* JADX WARN: Type inference failed for: r4v95 */
    /* JADX WARN: Type inference failed for: r4v98 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x02d7 -> B:42:0x02e6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x02f2 -> B:44:0x02f8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r88) {
        /*
            Method dump skipped, instruction units count: 5006
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.ChatViewModel$runAgentLoopBody$45$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ToolExecutionResult invokeSuspend$lambda$15$lambda$12() {
        return new ToolExecutionResult(ForegroundToolInterrupts.INTERRUPTED_RESULT, false, (byte[]) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 508, (DefaultConstructorMarker) null);
    }
}
