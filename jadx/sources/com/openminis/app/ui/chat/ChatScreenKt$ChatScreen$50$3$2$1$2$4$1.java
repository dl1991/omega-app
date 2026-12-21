package com.openminis.app.ui.chat;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.openminis.app.diagnostics.PerfLongCtx;
import com.openminis.app.diagnostics.StreamJitterProbe;
import com.openminis.app.diagnostics.StreamPerfMonitor;
import com.openminis.app.ui.chat.search.ChatSearchController;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlin.time.DurationKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$4$1", f = "ChatScreen.kt", i = {0}, l = {4136}, m = "invokeSuspend", n = {"streamWasActive"}, s = {"L$0"})
final class ChatScreenKt$ChatScreen$50$3$2$1$2$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ChatSearchController $chatSearch;
    final /* synthetic */ MutableState<List<FlatChatItem>> $flatItems$delegate;
    final /* synthetic */ MutableState<Map<String, Integer>> $flatRowIndexByKey;
    final /* synthetic */ StreamGrowRevealTracker $growRevealTracker;
    final /* synthetic */ MutableState<Long> $lastColdPrewarmMs$delegate;
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ LiveMessageTracker $liveMessageTracker;
    final /* synthetic */ State<List<ChatMessage>> $messages$delegate;
    final /* synthetic */ Function2<List<String>, Continuation<? super Unit>, Object> $prewarmMarkdown;
    final /* synthetic */ String $sessionId;
    final /* synthetic */ ChatToggleAnchor $toggleAnchor;
    final /* synthetic */ ToolFoldController $toolFold;
    final /* synthetic */ MutableState<Boolean> $userScrolledAway$delegate;
    final /* synthetic */ ChatViewModel $viewModel;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChatScreenKt$ChatScreen$50$3$2$1$2$4$1(ChatViewModel chatViewModel, ToolFoldController toolFoldController, State<? extends List<ChatMessage>> state, String str, LiveMessageTracker liveMessageTracker, ChatSearchController chatSearchController, ChatToggleAnchor chatToggleAnchor, MutableState<Map<String, Integer>> mutableState, MutableState<List<FlatChatItem>> mutableState2, Function2<? super List<String>, ? super Continuation<? super Unit>, ? extends Object> function2, MutableState<Long> mutableState3, LazyListState lazyListState, StreamGrowRevealTracker streamGrowRevealTracker, MutableState<Boolean> mutableState4, Continuation<? super ChatScreenKt$ChatScreen$50$3$2$1$2$4$1> continuation) {
        super(2, continuation);
        this.$viewModel = chatViewModel;
        this.$toolFold = toolFoldController;
        this.$messages$delegate = state;
        this.$sessionId = str;
        this.$liveMessageTracker = liveMessageTracker;
        this.$chatSearch = chatSearchController;
        this.$toggleAnchor = chatToggleAnchor;
        this.$flatRowIndexByKey = mutableState;
        this.$flatItems$delegate = mutableState2;
        this.$prewarmMarkdown = function2;
        this.$lastColdPrewarmMs$delegate = mutableState3;
        this.$listState = lazyListState;
        this.$growRevealTracker = streamGrowRevealTracker;
        this.$userScrolledAway$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChatScreenKt$ChatScreen$50$3$2$1$2$4$1 chatScreenKt$ChatScreen$50$3$2$1$2$4$1 = new ChatScreenKt$ChatScreen$50$3$2$1$2$4$1(this.$viewModel, this.$toolFold, this.$messages$delegate, this.$sessionId, this.$liveMessageTracker, this.$chatSearch, this.$toggleAnchor, this.$flatRowIndexByKey, this.$flatItems$delegate, this.$prewarmMarkdown, this.$lastColdPrewarmMs$delegate, this.$listState, this.$growRevealTracker, this.$userScrolledAway$delegate, continuation);
        chatScreenKt$ChatScreen$50$3$2$1$2$4$1.L$0 = obj;
        return chatScreenKt$ChatScreen$50$3$2$1$2$4$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatScreenKt$ChatScreen$50$3$2$1$2$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:34:0x010d  */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [T, java.util.Set] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) throws Throwable {
        Ref.BooleanRef streamWasActive;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CoroutineScope $this$LaunchedEffect = (CoroutineScope) this.L$0;
                Ref.ObjectRef frozenRows = new Ref.ObjectRef();
                frozenRows.element = CollectionsKt.emptyList();
                Ref.ObjectRef frozenKeys = new Ref.ObjectRef();
                frozenKeys.element = SetsKt.emptySet();
                Ref.IntRef frozenSplitIdx = new Ref.IntRef();
                frozenSplitIdx.element = -1;
                Ref.BooleanRef streamWasActive2 = new Ref.BooleanRef();
                try {
                    Flow flowSample = FlowKt.sample(FlowKt.conflate(FlowKt.combine(FlowKt.flowOf(ChatScreenKt.ChatScreen$lambda$28(this.$messages$delegate)), this.$viewModel.getStreamingById(), this.$toolFold.getChanges(), new AnonymousClass1(null))), 80L);
                    try {
                        streamWasActive = streamWasActive2;
                        try {
                            this.L$0 = streamWasActive;
                            this.label = 1;
                            if (flowSample.collect(new AnonymousClass2(streamWasActive2, this.$sessionId, this.$liveMessageTracker, frozenSplitIdx, frozenRows, frozenKeys, $this$LaunchedEffect, this.$chatSearch, this.$toolFold, this.$toggleAnchor, this.$flatRowIndexByKey, this.$flatItems$delegate, this.$prewarmMarkdown, this.$lastColdPrewarmMs$delegate, this.$viewModel, this.$listState, this.$growRevealTracker, this.$userScrolledAway$delegate), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            if (streamWasActive.element) {
                                StreamPerfMonitor.INSTANCE.turnEnd();
                            }
                            return Unit.INSTANCE;
                        } catch (Throwable th) {
                            th = th;
                            if (streamWasActive.element) {
                                StreamPerfMonitor.INSTANCE.turnEnd();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        streamWasActive = streamWasActive2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    streamWasActive = streamWasActive2;
                }
                break;
            case 1:
                streamWasActive = (Ref.BooleanRef) this.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    if (streamWasActive.element) {
                        StreamPerfMonitor.INSTANCE.turnEnd();
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th4) {
                    th = th4;
                    if (streamWasActive.element) {
                        StreamPerfMonitor.INSTANCE.turnEnd();
                    }
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$4$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatScreen.kt */
    @Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\u0010\u0000\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\t\u001a\u00020\nH\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lcom/openminis/app/ui/chat/ChatMessage;", "", "", "Lcom/openminis/app/ui/chat/StreamingDelta;", "msgs", "stream", "<unused var>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$4$1$1", f = "ChatScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function4<List<? extends ChatMessage>, Map<String, ? extends StreamingDelta>, Integer, Continuation<? super Pair<? extends List<? extends ChatMessage>, ? extends Map<String, ? extends StreamingDelta>>>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(4, continuation);
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(List<? extends ChatMessage> list, Map<String, ? extends StreamingDelta> map, Integer num, Continuation<? super Pair<? extends List<? extends ChatMessage>, ? extends Map<String, ? extends StreamingDelta>>> continuation) {
            return invoke((List<ChatMessage>) list, (Map<String, StreamingDelta>) map, num.intValue(), (Continuation<? super Pair<? extends List<ChatMessage>, ? extends Map<String, StreamingDelta>>>) continuation);
        }

        public final Object invoke(List<ChatMessage> list, Map<String, StreamingDelta> map, int i, Continuation<? super Pair<? extends List<ChatMessage>, ? extends Map<String, StreamingDelta>>> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = list;
            anonymousClass1.L$1 = map;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    List msgs = (List) this.L$0;
                    Map stream = (Map) this.L$1;
                    return TuplesKt.to(msgs, stream);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$4$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: ChatScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2<T> implements FlowCollector {
        final /* synthetic */ CoroutineScope $$this$LaunchedEffect;
        final /* synthetic */ ChatSearchController $chatSearch;
        final /* synthetic */ MutableState<List<FlatChatItem>> $flatItems$delegate;
        final /* synthetic */ MutableState<Map<String, Integer>> $flatRowIndexByKey;
        final /* synthetic */ Ref.ObjectRef<Set<String>> $frozenKeys;
        final /* synthetic */ Ref.ObjectRef<List<FlatChatItem>> $frozenRows;
        final /* synthetic */ Ref.IntRef $frozenSplitIdx;
        final /* synthetic */ StreamGrowRevealTracker $growRevealTracker;
        final /* synthetic */ MutableState<Long> $lastColdPrewarmMs$delegate;
        final /* synthetic */ LazyListState $listState;
        final /* synthetic */ LiveMessageTracker $liveMessageTracker;
        final /* synthetic */ Function2<List<String>, Continuation<? super Unit>, Object> $prewarmMarkdown;
        final /* synthetic */ String $sessionId;
        final /* synthetic */ Ref.BooleanRef $streamWasActive;
        final /* synthetic */ ChatToggleAnchor $toggleAnchor;
        final /* synthetic */ ToolFoldController $toolFold;
        final /* synthetic */ MutableState<Boolean> $userScrolledAway$delegate;
        final /* synthetic */ ChatViewModel $viewModel;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Ref.BooleanRef booleanRef, String str, LiveMessageTracker liveMessageTracker, Ref.IntRef intRef, Ref.ObjectRef<List<FlatChatItem>> objectRef, Ref.ObjectRef<Set<String>> objectRef2, CoroutineScope coroutineScope, ChatSearchController chatSearchController, ToolFoldController toolFoldController, ChatToggleAnchor chatToggleAnchor, MutableState<Map<String, Integer>> mutableState, MutableState<List<FlatChatItem>> mutableState2, Function2<? super List<String>, ? super Continuation<? super Unit>, ? extends Object> function2, MutableState<Long> mutableState3, ChatViewModel chatViewModel, LazyListState lazyListState, StreamGrowRevealTracker streamGrowRevealTracker, MutableState<Boolean> mutableState4) {
            this.$streamWasActive = booleanRef;
            this.$sessionId = str;
            this.$liveMessageTracker = liveMessageTracker;
            this.$frozenSplitIdx = intRef;
            this.$frozenRows = objectRef;
            this.$frozenKeys = objectRef2;
            this.$$this$LaunchedEffect = coroutineScope;
            this.$chatSearch = chatSearchController;
            this.$toolFold = toolFoldController;
            this.$toggleAnchor = chatToggleAnchor;
            this.$flatRowIndexByKey = mutableState;
            this.$flatItems$delegate = mutableState2;
            this.$prewarmMarkdown = function2;
            this.$lastColdPrewarmMs$delegate = mutableState3;
            this.$viewModel = chatViewModel;
            this.$listState = lazyListState;
            this.$growRevealTracker = streamGrowRevealTracker;
            this.$userScrolledAway$delegate = mutableState4;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
            return emit((Pair<? extends List<ChatMessage>, ? extends Map<String, StreamingDelta>>) value, (Continuation<? super Unit>) $completion);
        }

        /* JADX WARN: Code duplicated, block: B:100:0x0376 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:101:0x0377  */
        /* JADX WARN: Code duplicated, block: B:105:0x0386  */
        /* JADX WARN: Code duplicated, block: B:106:0x038d  */
        /* JADX WARN: Code duplicated, block: B:109:0x03ab  */
        /* JADX WARN: Code duplicated, block: B:110:0x03b0  */
        /* JADX WARN: Code duplicated, block: B:113:0x03e4  */
        /* JADX WARN: Code duplicated, block: B:116:0x03f3  */
        /* JADX WARN: Code duplicated, block: B:119:0x040f A[LOOP:0: B:114:0x03ed->B:119:0x040f, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:123:0x0419  */
        /* JADX WARN: Code duplicated, block: B:126:0x0429  */
        /* JADX WARN: Code duplicated, block: B:127:0x042b  */
        /* JADX WARN: Code duplicated, block: B:130:0x0436  */
        /* JADX WARN: Code duplicated, block: B:135:0x0444  */
        /* JADX WARN: Code duplicated, block: B:139:0x0466 A[LOOP:1: B:137:0x0460->B:139:0x0466, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:142:0x0496  */
        /* JADX WARN: Code duplicated, block: B:143:0x0498  */
        /* JADX WARN: Code duplicated, block: B:146:0x049f  */
        /* JADX WARN: Code duplicated, block: B:150:0x04c1  */
        /* JADX WARN: Code duplicated, block: B:152:0x04c9  */
        /* JADX WARN: Code duplicated, block: B:156:0x04fb  */
        /* JADX WARN: Code duplicated, block: B:157:0x04fd  */
        /* JADX WARN: Code duplicated, block: B:160:0x051d  */
        /* JADX WARN: Code duplicated, block: B:161:0x0520  */
        /* JADX WARN: Code duplicated, block: B:164:0x0539  */
        /* JADX WARN: Code duplicated, block: B:169:0x0412 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:170:0x040c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:174:0x04cc A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:52:0x01c5 A[LOOP:3: B:50:0x01bf->B:52:0x01c5, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
        /* JADX WARN: Code duplicated, block: B:80:0x0296  */
        /* JADX WARN: Code duplicated, block: B:88:0x02b0  */
        /* JADX WARN: Code duplicated, block: B:89:0x02b3  */
        /* JADX WARN: Code duplicated, block: B:92:0x02ef  */
        /* JADX WARN: Code duplicated, block: B:97:0x033a  */
        /* JADX WARN: Code duplicated, block: B:98:0x033f  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r13v5, types: [T, java.util.Collection] */
        /* JADX WARN: Type inference failed for: r4v7, types: [T, java.util.List] */
        public final Object emit(Pair<? extends List<ChatMessage>, ? extends Map<String, StreamingDelta>> pair, Continuation<? super Unit> continuation) {
            ChatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1 chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1;
            AnonymousClass2<T> anonymousClass2;
            long jNanoTime;
            int size;
            int i;
            Object obj;
            Set<String> set;
            AnonymousClass2<T> anonymousClass3;
            List<ChatMessage> list;
            int i2;
            Map<String, StreamingDelta> map;
            long j;
            int i3;
            Object objWithContext;
            Object obj2;
            int i4;
            List<ChatMessage> list2;
            boolean z;
            Set<String> set2;
            long j2;
            Object objWithContext2;
            Object obj3;
            List<ChatMessage> list3;
            AnonymousClass2<T> anonymousClass4;
            Map<String, StreamingDelta> map2;
            List listEmptyList;
            ?? r4;
            long jNanoTime2;
            ?? r13;
            Iterator<T> it;
            String str;
            String rawText;
            List<FlatChatItem> listPlus;
            List<ChatMessage> listStreamingOverlaySubset;
            ChatViewModel chatViewModel;
            LazyListState lazyListState;
            StreamGrowRevealTracker streamGrowRevealTracker;
            MutableState<Boolean> mutableState;
            int i5;
            String strSubstringBefore$default;
            String str2;
            boolean z2;
            int i6;
            ArrayList arrayList;
            ArrayList arrayList2;
            boolean z3;
            Map mapCreateMapBuilder;
            int i7;
            int i8;
            boolean z4;
            boolean z5;
            ListIterator<ChatMessage> listIterator;
            Object obj4;
            ChatMessage chatMessage;
            String id;
            ChatMessage chatMessagePrevious;
            ChatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1 chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$2;
            if (continuation instanceof ChatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1) {
                chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1 = (ChatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1) continuation;
                if ((chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.label & Integer.MIN_VALUE) != 0) {
                    chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.label -= Integer.MIN_VALUE;
                } else {
                    chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1 = new ChatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1(this, continuation);
                }
            } else {
                chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1 = new ChatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1(this, continuation);
            }
            Object obj5 = chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj5);
                    anonymousClass2 = this;
                    List<ChatMessage> listComponent1 = pair.component1();
                    Map<String, StreamingDelta> mapComponent2 = pair.component2();
                    jNanoTime = System.nanoTime();
                    if (!mapComponent2.isEmpty() && !anonymousClass2.$streamWasActive.element) {
                        anonymousClass2.$streamWasActive.element = true;
                        StreamPerfMonitor.INSTANCE.turnStart(anonymousClass2.$sessionId);
                    }
                    Set<String> setUpdate = anonymousClass2.$liveMessageTracker.update(listComponent1, mapComponent2.keySet());
                    if (mapComponent2.isEmpty()) {
                        size = listComponent1.size();
                    } else {
                        int i9 = 0;
                        Iterator<ChatMessage> it2 = listComponent1.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                i9 = -1;
                            } else if (!mapComponent2.containsKey(it2.next().getId())) {
                                i9++;
                            }
                        }
                        size = i9;
                        if (size < 0) {
                            size = listComponent1.size();
                        }
                    }
                    i = size;
                    int i10 = i == anonymousClass2.$frozenSplitIdx.element ? 1 : 0;
                    if (i10 == 0) {
                        long jNanoTime3 = System.nanoTime();
                        boolean zIsEmpty = ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$22(anonymousClass2.$flatItems$delegate).isEmpty();
                        if (zIsEmpty && mapComponent2.isEmpty()) {
                            PerfLongCtx.INSTANCE.step(anonymousClass2.$sessionId, "buildFlatChatItems.start", "msgCount=" + listComponent1.size());
                        }
                        CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
                        i3 = i10;
                        ChatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$rows$1 chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$rows$1 = new ChatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$rows$1(listComponent1, i, anonymousClass2.$sessionId, setUpdate, null);
                        chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.L$0 = anonymousClass2;
                        chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.L$1 = listComponent1;
                        chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.L$2 = mapComponent2;
                        chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.L$3 = setUpdate;
                        chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.J$0 = jNanoTime;
                        chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.I$0 = i;
                        chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.I$1 = i3;
                        chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.J$1 = jNanoTime3;
                        chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.Z$0 = zIsEmpty;
                        chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.label = 1;
                        objWithContext = BuildersKt.withContext(coroutineDispatcher, chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$rows$1, chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1);
                        obj2 = coroutine_suspended;
                        if (objWithContext == obj2) {
                            return obj2;
                        }
                        i4 = i;
                        list2 = listComponent1;
                        z = zIsEmpty;
                        set2 = setUpdate;
                        map = mapComponent2;
                        j2 = jNanoTime3;
                        r4 = (T) ((List) objWithContext);
                        obj = obj2;
                        jNanoTime2 = (System.nanoTime() - j2) / ((long) DurationKt.NANOS_IN_MILLIS);
                        anonymousClass2.$frozenRows.element = r4;
                        Ref.ObjectRef<Set<String>> objectRef = anonymousClass2.$frozenKeys;
                        r13 = (T) ((Collection) new HashSet());
                        it = ((Iterable) r4).iterator();
                        while (it.hasNext()) {
                            r13.add(((FlatChatItem) it.next()).getKey());
                            i3 = i3;
                        }
                        int i11 = i3;
                        objectRef.element = r13;
                        anonymousClass2.$frozenSplitIdx.element = i4;
                        if (map.isEmpty() || ((Collection) r4).isEmpty()) {
                            i4 = i4;
                            set2 = set2;
                        } else {
                            ArrayList arrayList3 = new ArrayList();
                            Ref.IntRef intRef = new Ref.IntRef();
                            Iterator it3 = CollectionsKt.asReversed(r4).iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    i4 = i4;
                                    FlatChatItem flatChatItem = (FlatChatItem) it3.next();
                                    set2 = set2;
                                    if (arrayList3.size() < 16 && intRef.element < 96000) {
                                        FlatChatItem.AssistantMarkdownBlock assistantMarkdownBlock = flatChatItem instanceof FlatChatItem.AssistantMarkdownBlock ? (FlatChatItem.AssistantMarkdownBlock) flatChatItem : null;
                                        if (assistantMarkdownBlock != null && (rawText = assistantMarkdownBlock.getRawText()) != null) {
                                            arrayList3.add(rawText);
                                            intRef.element += rawText.length();
                                        }
                                    }
                                } else {
                                    i4 = i4;
                                    set2 = set2;
                                }
                            }
                            if (!arrayList3.isEmpty()) {
                                BuildersKt__Builders_commonKt.launch$default(anonymousClass2.$$this$LaunchedEffect, Dispatchers.getDefault(), null, new C02292(anonymousClass2.$prewarmMarkdown, arrayList3, anonymousClass2.$sessionId, intRef, anonymousClass2.$lastColdPrewarmMs$delegate, null), 2, null);
                            }
                        }
                        if ((z || jNanoTime2 >= 50) && map.isEmpty()) {
                            PerfLongCtx perfLongCtx = PerfLongCtx.INSTANCE;
                            String str3 = anonymousClass2.$sessionId;
                            if (z) {
                                str = "buildFlatChatItems.firstBuild";
                            } else {
                                str = "buildFlatChatItems.slow";
                            }
                            perfLongCtx.step(str3, str, "msgCount=" + list2.size() + " rowCount=" + r4.size() + " buildMs=" + jNanoTime2);
                            if (r4.size() > 3000) {
                                PerfLongCtx.INSTANCE.step(anonymousClass2.$sessionId, "buildFlatChatItems.highRowCount", "rowCount=" + r4.size() + " threshold=3000 msgCount=" + list2.size());
                            }
                        }
                        i2 = i11;
                        anonymousClass3 = anonymousClass2;
                        list = list2;
                        set = set2;
                        i = i4;
                        j = jNanoTime;
                    } else {
                        obj = coroutine_suspended;
                        set = setUpdate;
                        anonymousClass3 = anonymousClass2;
                        list = listComponent1;
                        i2 = i10;
                        map = mapComponent2;
                        j = jNanoTime;
                    }
                    if (i >= list.size()) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        CoroutineDispatcher coroutineDispatcher2 = Dispatchers.getDefault();
                        ChatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$liveRows$1 chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$liveRows$1 = new ChatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$liveRows$1(list, map, i, anonymousClass3.$frozenKeys, set, null);
                        chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.L$0 = anonymousClass3;
                        chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.L$1 = list;
                        chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.L$2 = map;
                        chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.L$3 = null;
                        chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.J$0 = j;
                        chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.I$0 = i2;
                        chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.label = 2;
                        objWithContext2 = BuildersKt.withContext(coroutineDispatcher2, chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$liveRows$1, chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1);
                        obj3 = obj;
                        if (objWithContext2 == obj3) {
                            return obj3;
                        }
                        list3 = list;
                        anonymousClass4 = anonymousClass3;
                        map2 = map;
                        listEmptyList = (List) objWithContext2;
                        map = map2;
                        list = list3;
                        anonymousClass3 = anonymousClass4;
                    }
                    if (listEmptyList.isEmpty()) {
                        listPlus = anonymousClass3.$frozenRows.element;
                    } else {
                        listPlus = CollectionsKt.plus((Collection) anonymousClass3.$frozenRows.element, (Iterable) listEmptyList);
                    }
                    anonymousClass3.$chatSearch.onRows(listPlus);
                    MutableState<List<FlatChatItem>> mutableState2 = anonymousClass3.$flatItems$delegate;
                    ToolFoldController toolFoldController = anonymousClass3.$toolFold;
                    if (map.isEmpty()) {
                        listStreamingOverlaySubset = CollectionsKt.emptyList();
                    } else {
                        listStreamingOverlaySubset = ChatFlatItemsKt.streamingOverlaySubset(list, map);
                    }
                    mutableState2.setValue(toolFoldController.fold(listPlus, list, listStreamingOverlaySubset));
                    anonymousClass3.$toggleAnchor.restoreRow(ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$22(anonymousClass3.$flatItems$delegate));
                    CoroutineScope coroutineScope = anonymousClass3.$$this$LaunchedEffect;
                    chatViewModel = anonymousClass3.$viewModel;
                    lazyListState = anonymousClass3.$listState;
                    streamGrowRevealTracker = anonymousClass3.$growRevealTracker;
                    mutableState = anonymousClass3.$userScrolledAway$delegate;
                    MutableState<List<FlatChatItem>> mutableState3 = anonymousClass3.$flatItems$delegate;
                    i5 = 0;
                    if (chatViewModel.isStreaming().getValue().booleanValue()) {
                        listIterator = list.listIterator(list.size());
                        while (true) {
                            if (listIterator.hasPrevious()) {
                                chatMessagePrevious = listIterator.previous();
                                chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$2 = chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1;
                                if (Intrinsics.areEqual(chatMessagePrevious.getRole(), "assistant")) {
                                    obj4 = chatMessagePrevious;
                                } else {
                                    chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1 = chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$2;
                                }
                            } else {
                                obj4 = null;
                            }
                        }
                        chatMessage = (ChatMessage) obj4;
                        if (chatMessage != null || (id = chatMessage.getId()) == null) {
                            strSubstringBefore$default = null;
                        } else {
                            strSubstringBefore$default = StringsKt.substringBefore$default(id, '#', (String) null, 2, (Object) null);
                        }
                    } else {
                        strSubstringBefore$default = null;
                    }
                    str2 = strSubstringBefore$default;
                    if (ChatScreenKt.ChatScreen$lambda$202(mutableState) && lazyListState.getFirstVisibleItemIndex() == 0 && lazyListState.getFirstVisibleItemScrollOffset() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    List<FlatChatItem> listInvoke$lambda$219$lambda$218$lambda$108$lambda$22 = ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$22(mutableState3);
                    i6 = 0;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listInvoke$lambda$219$lambda$218$lambda$108$lambda$22, 10));
                    for (FlatChatItem flatChatItem2 : listInvoke$lambda$219$lambda$218$lambda$108$lambda$22) {
                        arrayList.add(new StreamGrowRevealTracker.Row(flatChatItem2.getKey(), StreamGrowRevealKt.growOwnerMessageId(flatChatItem2)));
                        i6 = i6;
                        i5 = i5;
                    }
                    arrayList2 = arrayList;
                    if (z2) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (streamGrowRevealTracker.onRows(arrayList2, str2, z3)) {
                        lazyListState.requestScrollToItem(0, 0);
                    }
                    MutableState<Map<String, Integer>> mutableState4 = anonymousClass3.$flatRowIndexByKey;
                    MutableState<List<FlatChatItem>> mutableState5 = anonymousClass3.$flatItems$delegate;
                    mapCreateMapBuilder = MapsKt.createMapBuilder();
                    i7 = 0;
                    i8 = 0;
                    for (T t : ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$22(mutableState5)) {
                        int i12 = i8 + 1;
                        if (i8 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        mapCreateMapBuilder.put(((FlatChatItem) t).getKey(), Boxing.boxInt(i8));
                        i8 = i12;
                        i7 = i7;
                    }
                    mutableState4.setValue(MapsKt.build(mapCreateMapBuilder));
                    long jNanoTime4 = (System.nanoTime() - j) / ((long) DurationKt.NANOS_IN_MILLIS);
                    if (i2 != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    StreamJitterProbe.flatten(jNanoTime4, z4, anonymousClass3.$frozenRows.element.size(), listEmptyList.size(), map.isEmpty());
                    StreamPerfMonitor streamPerfMonitor = StreamPerfMonitor.INSTANCE;
                    long jNanoTime5 = System.nanoTime() - j;
                    if (i2 != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    streamPerfMonitor.tick(jNanoTime5, z5, anonymousClass3.$frozenRows.element.size(), listEmptyList.size());
                    if (map.isEmpty() && anonymousClass3.$streamWasActive.element) {
                        anonymousClass3.$streamWasActive.element = false;
                        StreamPerfMonitor.INSTANCE.turnEnd();
                    }
                    return Unit.INSTANCE;
                case 1:
                    z = chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.Z$0;
                    j2 = chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.J$1;
                    int i13 = chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.I$1;
                    int i14 = chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.I$0;
                    long j3 = chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.J$0;
                    set2 = (Set) chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.L$3;
                    map = (Map) chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.L$2;
                    List<ChatMessage> list4 = (List) chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.L$1;
                    anonymousClass2 = (AnonymousClass2) chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.L$0;
                    ResultKt.throwOnFailure(obj5);
                    list2 = list4;
                    i3 = i13;
                    obj2 = coroutine_suspended;
                    i4 = i14;
                    objWithContext = obj5;
                    jNanoTime = j3;
                    r4 = (T) ((List) objWithContext);
                    obj = obj2;
                    jNanoTime2 = (System.nanoTime() - j2) / ((long) DurationKt.NANOS_IN_MILLIS);
                    anonymousClass2.$frozenRows.element = r4;
                    Ref.ObjectRef<Set<String>> objectRef2 = anonymousClass2.$frozenKeys;
                    r13 = (T) ((Collection) new HashSet());
                    it = ((Iterable) r4).iterator();
                    while (it.hasNext()) {
                        r13.add(((FlatChatItem) it.next()).getKey());
                        i3 = i3;
                    }
                    int i15 = i3;
                    objectRef2.element = r13;
                    anonymousClass2.$frozenSplitIdx.element = i4;
                    if (map.isEmpty()) {
                        i4 = i4;
                        set2 = set2;
                    } else {
                        i4 = i4;
                        set2 = set2;
                    }
                    if (z) {
                        PerfLongCtx perfLongCtx2 = PerfLongCtx.INSTANCE;
                        String str4 = anonymousClass2.$sessionId;
                        if (z) {
                            str = "buildFlatChatItems.firstBuild";
                        } else {
                            str = "buildFlatChatItems.slow";
                        }
                        perfLongCtx2.step(str4, str, "msgCount=" + list2.size() + " rowCount=" + r4.size() + " buildMs=" + jNanoTime2);
                        if (r4.size() > 3000) {
                            PerfLongCtx.INSTANCE.step(anonymousClass2.$sessionId, "buildFlatChatItems.highRowCount", "rowCount=" + r4.size() + " threshold=3000 msgCount=" + list2.size());
                        }
                    } else {
                        PerfLongCtx perfLongCtx3 = PerfLongCtx.INSTANCE;
                        String str5 = anonymousClass2.$sessionId;
                        if (z) {
                            str = "buildFlatChatItems.firstBuild";
                        } else {
                            str = "buildFlatChatItems.slow";
                        }
                        perfLongCtx3.step(str5, str, "msgCount=" + list2.size() + " rowCount=" + r4.size() + " buildMs=" + jNanoTime2);
                        if (r4.size() > 3000) {
                            PerfLongCtx.INSTANCE.step(anonymousClass2.$sessionId, "buildFlatChatItems.highRowCount", "rowCount=" + r4.size() + " threshold=3000 msgCount=" + list2.size());
                        }
                    }
                    i2 = i15;
                    anonymousClass3 = anonymousClass2;
                    list = list2;
                    set = set2;
                    i = i4;
                    j = jNanoTime;
                    if (i >= list.size()) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        CoroutineDispatcher coroutineDispatcher3 = Dispatchers.getDefault();
                        ChatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$liveRows$1 chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$liveRows$2 = new ChatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$liveRows$1(list, map, i, anonymousClass3.$frozenKeys, set, null);
                        chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.L$0 = anonymousClass3;
                        chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.L$1 = list;
                        chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.L$2 = map;
                        chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.L$3 = null;
                        chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.J$0 = j;
                        chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.I$0 = i2;
                        chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.label = 2;
                        objWithContext2 = BuildersKt.withContext(coroutineDispatcher3, chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$liveRows$2, chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1);
                        obj3 = obj;
                        if (objWithContext2 == obj3) {
                            return obj3;
                        }
                        list3 = list;
                        anonymousClass4 = anonymousClass3;
                        map2 = map;
                        listEmptyList = (List) objWithContext2;
                        map = map2;
                        list = list3;
                        anonymousClass3 = anonymousClass4;
                    }
                    if (listEmptyList.isEmpty()) {
                        listPlus = anonymousClass3.$frozenRows.element;
                    } else {
                        listPlus = CollectionsKt.plus((Collection) anonymousClass3.$frozenRows.element, (Iterable) listEmptyList);
                    }
                    anonymousClass3.$chatSearch.onRows(listPlus);
                    MutableState<List<FlatChatItem>> mutableState6 = anonymousClass3.$flatItems$delegate;
                    ToolFoldController toolFoldController2 = anonymousClass3.$toolFold;
                    if (map.isEmpty()) {
                        listStreamingOverlaySubset = CollectionsKt.emptyList();
                    } else {
                        listStreamingOverlaySubset = ChatFlatItemsKt.streamingOverlaySubset(list, map);
                    }
                    mutableState6.setValue(toolFoldController2.fold(listPlus, list, listStreamingOverlaySubset));
                    anonymousClass3.$toggleAnchor.restoreRow(ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$22(anonymousClass3.$flatItems$delegate));
                    CoroutineScope coroutineScope2 = anonymousClass3.$$this$LaunchedEffect;
                    chatViewModel = anonymousClass3.$viewModel;
                    lazyListState = anonymousClass3.$listState;
                    streamGrowRevealTracker = anonymousClass3.$growRevealTracker;
                    mutableState = anonymousClass3.$userScrolledAway$delegate;
                    MutableState<List<FlatChatItem>> mutableState7 = anonymousClass3.$flatItems$delegate;
                    i5 = 0;
                    if (chatViewModel.isStreaming().getValue().booleanValue()) {
                        listIterator = list.listIterator(list.size());
                        while (true) {
                            if (listIterator.hasPrevious()) {
                                chatMessagePrevious = listIterator.previous();
                                chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$2 = chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1;
                                if (Intrinsics.areEqual(chatMessagePrevious.getRole(), "assistant")) {
                                    obj4 = chatMessagePrevious;
                                } else {
                                    chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1 = chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$2;
                                }
                            } else {
                                obj4 = null;
                            }
                        }
                        chatMessage = (ChatMessage) obj4;
                        if (chatMessage != null) {
                            strSubstringBefore$default = null;
                        } else {
                            strSubstringBefore$default = null;
                        }
                    } else {
                        strSubstringBefore$default = null;
                    }
                    str2 = strSubstringBefore$default;
                    if (ChatScreenKt.ChatScreen$lambda$202(mutableState)) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    List<FlatChatItem> listInvoke$lambda$219$lambda$218$lambda$108$lambda$23 = ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$22(mutableState7);
                    i6 = 0;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listInvoke$lambda$219$lambda$218$lambda$108$lambda$23, 10));
                    while (r15.hasNext()) {
                        arrayList.add(new StreamGrowRevealTracker.Row(flatChatItem2.getKey(), StreamGrowRevealKt.growOwnerMessageId(flatChatItem2)));
                        i6 = i6;
                        i5 = i5;
                    }
                    arrayList2 = arrayList;
                    if (z2) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (streamGrowRevealTracker.onRows(arrayList2, str2, z3)) {
                        lazyListState.requestScrollToItem(0, 0);
                    }
                    MutableState<Map<String, Integer>> mutableState8 = anonymousClass3.$flatRowIndexByKey;
                    MutableState<List<FlatChatItem>> mutableState9 = anonymousClass3.$flatItems$delegate;
                    mapCreateMapBuilder = MapsKt.createMapBuilder();
                    i7 = 0;
                    i8 = 0;
                    while (r13.hasNext()) {
                        int i16 = i8 + 1;
                        if (i8 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        mapCreateMapBuilder.put(((FlatChatItem) t).getKey(), Boxing.boxInt(i8));
                        i8 = i16;
                        i7 = i7;
                    }
                    mutableState8.setValue(MapsKt.build(mapCreateMapBuilder));
                    long jNanoTime6 = (System.nanoTime() - j) / ((long) DurationKt.NANOS_IN_MILLIS);
                    if (i2 != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    StreamJitterProbe.flatten(jNanoTime6, z4, anonymousClass3.$frozenRows.element.size(), listEmptyList.size(), map.isEmpty());
                    StreamPerfMonitor streamPerfMonitor2 = StreamPerfMonitor.INSTANCE;
                    long jNanoTime7 = System.nanoTime() - j;
                    if (i2 != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    streamPerfMonitor2.tick(jNanoTime7, z5, anonymousClass3.$frozenRows.element.size(), listEmptyList.size());
                    if (map.isEmpty()) {
                        anonymousClass3.$streamWasActive.element = false;
                        StreamPerfMonitor.INSTANCE.turnEnd();
                    }
                    return Unit.INSTANCE;
                case 2:
                    i2 = chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.I$0;
                    j = chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.J$0;
                    map2 = (Map) chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.L$2;
                    list3 = (List) chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.L$1;
                    anonymousClass4 = (AnonymousClass2) chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1.L$0;
                    ResultKt.throwOnFailure(obj5);
                    objWithContext2 = obj5;
                    listEmptyList = (List) objWithContext2;
                    map = map2;
                    list = list3;
                    anonymousClass3 = anonymousClass4;
                    if (listEmptyList.isEmpty()) {
                        listPlus = anonymousClass3.$frozenRows.element;
                    } else {
                        listPlus = CollectionsKt.plus((Collection) anonymousClass3.$frozenRows.element, (Iterable) listEmptyList);
                    }
                    anonymousClass3.$chatSearch.onRows(listPlus);
                    MutableState<List<FlatChatItem>> mutableState10 = anonymousClass3.$flatItems$delegate;
                    ToolFoldController toolFoldController3 = anonymousClass3.$toolFold;
                    if (map.isEmpty()) {
                        listStreamingOverlaySubset = CollectionsKt.emptyList();
                    } else {
                        listStreamingOverlaySubset = ChatFlatItemsKt.streamingOverlaySubset(list, map);
                    }
                    mutableState10.setValue(toolFoldController3.fold(listPlus, list, listStreamingOverlaySubset));
                    anonymousClass3.$toggleAnchor.restoreRow(ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$22(anonymousClass3.$flatItems$delegate));
                    CoroutineScope coroutineScope3 = anonymousClass3.$$this$LaunchedEffect;
                    chatViewModel = anonymousClass3.$viewModel;
                    lazyListState = anonymousClass3.$listState;
                    streamGrowRevealTracker = anonymousClass3.$growRevealTracker;
                    mutableState = anonymousClass3.$userScrolledAway$delegate;
                    MutableState<List<FlatChatItem>> mutableState11 = anonymousClass3.$flatItems$delegate;
                    i5 = 0;
                    if (chatViewModel.isStreaming().getValue().booleanValue()) {
                        listIterator = list.listIterator(list.size());
                        while (true) {
                            if (listIterator.hasPrevious()) {
                                chatMessagePrevious = listIterator.previous();
                                chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$2 = chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1;
                                if (Intrinsics.areEqual(chatMessagePrevious.getRole(), "assistant")) {
                                    obj4 = chatMessagePrevious;
                                } else {
                                    chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1 = chatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$2;
                                }
                            } else {
                                obj4 = null;
                            }
                        }
                        chatMessage = (ChatMessage) obj4;
                        if (chatMessage != null) {
                            strSubstringBefore$default = null;
                        } else {
                            strSubstringBefore$default = null;
                        }
                    } else {
                        strSubstringBefore$default = null;
                    }
                    str2 = strSubstringBefore$default;
                    if (ChatScreenKt.ChatScreen$lambda$202(mutableState)) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    List<FlatChatItem> listInvoke$lambda$219$lambda$218$lambda$108$lambda$24 = ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$22(mutableState11);
                    i6 = 0;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listInvoke$lambda$219$lambda$218$lambda$108$lambda$24, 10));
                    while (r15.hasNext()) {
                        arrayList.add(new StreamGrowRevealTracker.Row(flatChatItem2.getKey(), StreamGrowRevealKt.growOwnerMessageId(flatChatItem2)));
                        i6 = i6;
                        i5 = i5;
                    }
                    arrayList2 = arrayList;
                    if (z2) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (streamGrowRevealTracker.onRows(arrayList2, str2, z3)) {
                        lazyListState.requestScrollToItem(0, 0);
                    }
                    MutableState<Map<String, Integer>> mutableState12 = anonymousClass3.$flatRowIndexByKey;
                    MutableState<List<FlatChatItem>> mutableState13 = anonymousClass3.$flatItems$delegate;
                    mapCreateMapBuilder = MapsKt.createMapBuilder();
                    i7 = 0;
                    i8 = 0;
                    while (r13.hasNext()) {
                        int i17 = i8 + 1;
                        if (i8 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        mapCreateMapBuilder.put(((FlatChatItem) t).getKey(), Boxing.boxInt(i8));
                        i8 = i17;
                        i7 = i7;
                    }
                    mutableState12.setValue(MapsKt.build(mapCreateMapBuilder));
                    long jNanoTime8 = (System.nanoTime() - j) / ((long) DurationKt.NANOS_IN_MILLIS);
                    if (i2 != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    StreamJitterProbe.flatten(jNanoTime8, z4, anonymousClass3.$frozenRows.element.size(), listEmptyList.size(), map.isEmpty());
                    StreamPerfMonitor streamPerfMonitor3 = StreamPerfMonitor.INSTANCE;
                    long jNanoTime9 = System.nanoTime() - j;
                    if (i2 != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    streamPerfMonitor3.tick(jNanoTime9, z5, anonymousClass3.$frozenRows.element.size(), listEmptyList.size());
                    if (map.isEmpty()) {
                        anonymousClass3.$streamWasActive.element = false;
                        StreamPerfMonitor.INSTANCE.turnEnd();
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ChatScreen.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$2", f = "ChatScreen.kt", i = {0}, l = {4213}, m = "invokeSuspend", n = {"tPrewarmNs"}, s = {"J$0"})
        static final class C02292 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Ref.IntRef $charSum;
            final /* synthetic */ MutableState<Long> $lastColdPrewarmMs$delegate;
            final /* synthetic */ Function2<List<String>, Continuation<? super Unit>, Object> $prewarmMarkdown;
            final /* synthetic */ List<String> $raws;
            final /* synthetic */ String $sessionId;
            long J$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C02292(Function2<? super List<String>, ? super Continuation<? super Unit>, ? extends Object> function2, List<String> list, String str, Ref.IntRef intRef, MutableState<Long> mutableState, Continuation<? super C02292> continuation) {
                super(2, continuation);
                this.$prewarmMarkdown = function2;
                this.$raws = list;
                this.$sessionId = str;
                this.$charSum = intRef;
                this.$lastColdPrewarmMs$delegate = mutableState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02292(this.$prewarmMarkdown, this.$raws, this.$sessionId, this.$charSum, this.$lastColdPrewarmMs$delegate, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C02292) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object $result) {
                long tPrewarmNs;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        long tPrewarmNs2 = System.nanoTime();
                        Function2<List<String>, Continuation<? super Unit>, Object> function2 = this.$prewarmMarkdown;
                        List<String> list = this.$raws;
                        this.J$0 = tPrewarmNs2;
                        this.label = 1;
                        if (function2.invoke(list, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        tPrewarmNs = tPrewarmNs2;
                        break;
                        break;
                    case 1:
                        tPrewarmNs = this.J$0;
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long prewarmMs = (System.nanoTime() - tPrewarmNs) / ((long) DurationKt.NANOS_IN_MILLIS);
                ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$30(this.$lastColdPrewarmMs$delegate, prewarmMs);
                PerfLongCtx.INSTANCE.step(this.$sessionId, "coldPrewarm.done", "rows=" + this.$raws.size() + " chars=" + this.$charSum.element + " prewarmMs=" + prewarmMs);
                return Unit.INSTANCE;
            }
        }
    }
}
