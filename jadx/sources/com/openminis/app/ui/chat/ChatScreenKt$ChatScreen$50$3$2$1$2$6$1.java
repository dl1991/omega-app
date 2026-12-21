package com.openminis.app.ui.chat;

import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.ui.chat.search.ChatSearchController;
import com.openminis.app.ui.chat.search.ChatSearchMatch;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$6$1", f = "ChatScreen.kt", i = {}, l = {4423}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$50$3$2$1$2$6$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ChatSearchController $chatSearch;
    final /* synthetic */ MutableState<List<FlatChatItem>> $flatItems$delegate;
    final /* synthetic */ MutableState<Long> $lastInterruptMs$delegate;
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ ToolFoldController $toolFold;
    final /* synthetic */ MutableState<Boolean> $userScrolledAway$delegate;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatScreenKt$ChatScreen$50$3$2$1$2$6$1(ChatSearchController chatSearchController, ToolFoldController toolFoldController, LazyListState lazyListState, MutableState<List<FlatChatItem>> mutableState, MutableState<Boolean> mutableState2, MutableState<Long> mutableState3, Continuation<? super ChatScreenKt$ChatScreen$50$3$2$1$2$6$1> continuation) {
        super(2, continuation);
        this.$chatSearch = chatSearchController;
        this.$toolFold = toolFoldController;
        this.$listState = lazyListState;
        this.$flatItems$delegate = mutableState;
        this.$userScrolledAway$delegate = mutableState2;
        this.$lastInterruptMs$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChatScreenKt$ChatScreen$50$3$2$1$2$6$1 chatScreenKt$ChatScreen$50$3$2$1$2$6$1 = new ChatScreenKt$ChatScreen$50$3$2$1$2$6$1(this.$chatSearch, this.$toolFold, this.$listState, this.$flatItems$delegate, this.$userScrolledAway$delegate, this.$lastInterruptMs$delegate, continuation);
        chatScreenKt$ChatScreen$50$3$2$1$2$6$1.L$0 = obj;
        return chatScreenKt$ChatScreen$50$3$2$1$2$6$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatScreenKt$ChatScreen$50$3$2$1$2$6$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$6$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1<T> implements FlowCollector {
        final /* synthetic */ CoroutineScope $$this$LaunchedEffect;
        final /* synthetic */ ChatSearchController $chatSearch;
        final /* synthetic */ MutableState<List<FlatChatItem>> $flatItems$delegate;
        final /* synthetic */ MutableState<Long> $lastInterruptMs$delegate;
        final /* synthetic */ LazyListState $listState;
        final /* synthetic */ ToolFoldController $toolFold;
        final /* synthetic */ MutableState<Boolean> $userScrolledAway$delegate;

        AnonymousClass1(ChatSearchController chatSearchController, ToolFoldController toolFoldController, CoroutineScope coroutineScope, LazyListState lazyListState, MutableState<List<FlatChatItem>> mutableState, MutableState<Boolean> mutableState2, MutableState<Long> mutableState3) {
            this.$chatSearch = chatSearchController;
            this.$toolFold = toolFoldController;
            this.$$this$LaunchedEffect = coroutineScope;
            this.$listState = lazyListState;
            this.$flatItems$delegate = mutableState;
            this.$userScrolledAway$delegate = mutableState2;
            this.$lastInterruptMs$delegate = mutableState3;
        }

        public static final /* synthetic */ Integer access$emit$lazyIndex(LazyListState listState, MutableState flatItems$delegate, String key) {
            return emit$lazyIndex(listState, flatItems$delegate, key);
        }

        /* JADX WARN: Code duplicated, block: B:38:0x00b0  */
        /* JADX WARN: Code duplicated, block: B:40:0x00d6 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:43:0x00ef  */
        /* JADX WARN: Code duplicated, block: B:45:0x0104 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:49:0x0109  */
        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public final Object emit(ChatSearchMatch match, Continuation<? super Unit> continuation) {
            ChatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1 chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1;
            AnonymousClass1<T> anonymousClass1;
            String key;
            Integer idx;
            String key2;
            AnonymousClass1<T> anonymousClass2;
            Object objWithTimeoutOrNull;
            int target;
            LazyListState lazyListState;
            int viewport;
            if (continuation instanceof ChatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1) {
                chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1 = (ChatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1) continuation;
                if ((chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1.label & Integer.MIN_VALUE) != 0) {
                    chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1.label -= Integer.MIN_VALUE;
                } else {
                    chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1 = new ChatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1(this, continuation);
                }
            } else {
                chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1 = new ChatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1(this, continuation);
            }
            Object $result = chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    anonymousClass1 = this;
                    key = match.getKey().getRowKey();
                    idx = emit$lazyIndex(anonymousClass1.$listState, anonymousClass1.$flatItems$delegate, key);
                    if (idx == null) {
                        FlatChatItem row = anonymousClass1.$chatSearch.rowFor(key);
                        String mid = row != null ? ToolFoldRowsKt.foldMessageId(row) : null;
                        String bid = row != null ? ToolFoldRowsKt.foldBlockId(row) : null;
                        String run = (mid == null || bid == null) ? null : anonymousClass1.$toolFold.runKeyContaining(mid, bid);
                        if (run != null) {
                            anonymousClass1.$toolFold.expand(run);
                            C02301 c02301 = new C02301(anonymousClass1.$listState, anonymousClass1.$flatItems$delegate, key, null);
                            chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1.L$0 = anonymousClass1;
                            chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1.L$1 = key;
                            chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1.label = 1;
                            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(1500L, c02301, chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1);
                            if (objWithTimeoutOrNull == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            idx = (Integer) objWithTimeoutOrNull;
                            AnonymousClass1<T> anonymousClass3 = anonymousClass1;
                            key2 = key;
                            anonymousClass2 = anonymousClass3;
                        }
                        if (idx == null) {
                            CoroutineScope coroutineScope = anonymousClass2.$$this$LaunchedEffect;
                            AppLogger.INSTANCE.info("ChatSearch", "[ChatSearch] navigate: row not shown key=" + StringsKt.take(key2, 48));
                            return Unit.INSTANCE;
                        }
                        target = idx.intValue();
                        ChatScreenKt.ChatScreen$lambda$203(anonymousClass2.$userScrolledAway$delegate, true);
                        ChatScreenKt.ChatScreen$lambda$227(anonymousClass2.$lastInterruptMs$delegate, System.currentTimeMillis());
                        lazyListState = anonymousClass2.$listState;
                        chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1.L$0 = anonymousClass2;
                        chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1.L$1 = null;
                        chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1.label = 2;
                        if (LazyListState.scrollToItem$default(lazyListState, target, 0, chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1, 2, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        long arg0$iv = anonymousClass2.$listState.getLayoutInfo().mo955getViewportSizeYbymL2g();
                        viewport = (int) (4294967295L & arg0$iv);
                        if (viewport > 0) {
                            chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1.L$0 = null;
                            chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1.label = 3;
                            if (ScrollExtensionsKt.scrollBy(anonymousClass2.$listState, -(viewport * 0.6f), chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    key2 = key;
                    anonymousClass2 = anonymousClass1;
                    if (idx == null) {
                        CoroutineScope coroutineScope2 = anonymousClass2.$$this$LaunchedEffect;
                        AppLogger.INSTANCE.info("ChatSearch", "[ChatSearch] navigate: row not shown key=" + StringsKt.take(key2, 48));
                        return Unit.INSTANCE;
                    }
                    target = idx.intValue();
                    ChatScreenKt.ChatScreen$lambda$203(anonymousClass2.$userScrolledAway$delegate, true);
                    ChatScreenKt.ChatScreen$lambda$227(anonymousClass2.$lastInterruptMs$delegate, System.currentTimeMillis());
                    lazyListState = anonymousClass2.$listState;
                    chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1.L$0 = anonymousClass2;
                    chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1.L$1 = null;
                    chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1.label = 2;
                    if (LazyListState.scrollToItem$default(lazyListState, target, 0, chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1, 2, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    long arg0$iv2 = anonymousClass2.$listState.getLayoutInfo().mo955getViewportSizeYbymL2g();
                    viewport = (int) (4294967295L & arg0$iv2);
                    if (viewport > 0) {
                        chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1.L$0 = null;
                        chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1.label = 3;
                        if (ScrollExtensionsKt.scrollBy(anonymousClass2.$listState, -(viewport * 0.6f), chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                case 1:
                    key = (String) chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1.L$1;
                    anonymousClass1 = (AnonymousClass1) chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1.L$0;
                    ResultKt.throwOnFailure($result);
                    objWithTimeoutOrNull = $result;
                    idx = (Integer) objWithTimeoutOrNull;
                    AnonymousClass1<T> anonymousClass4 = anonymousClass1;
                    key2 = key;
                    anonymousClass2 = anonymousClass4;
                    if (idx == null) {
                        CoroutineScope coroutineScope3 = anonymousClass2.$$this$LaunchedEffect;
                        AppLogger.INSTANCE.info("ChatSearch", "[ChatSearch] navigate: row not shown key=" + StringsKt.take(key2, 48));
                        return Unit.INSTANCE;
                    }
                    target = idx.intValue();
                    ChatScreenKt.ChatScreen$lambda$203(anonymousClass2.$userScrolledAway$delegate, true);
                    ChatScreenKt.ChatScreen$lambda$227(anonymousClass2.$lastInterruptMs$delegate, System.currentTimeMillis());
                    lazyListState = anonymousClass2.$listState;
                    chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1.L$0 = anonymousClass2;
                    chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1.L$1 = null;
                    chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1.label = 2;
                    if (LazyListState.scrollToItem$default(lazyListState, target, 0, chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1, 2, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    long arg0$iv3 = anonymousClass2.$listState.getLayoutInfo().mo955getViewportSizeYbymL2g();
                    viewport = (int) (4294967295L & arg0$iv3);
                    if (viewport > 0) {
                        chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1.L$0 = null;
                        chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1.label = 3;
                        if (ScrollExtensionsKt.scrollBy(anonymousClass2.$listState, -(viewport * 0.6f), chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                case 2:
                    anonymousClass2 = (AnonymousClass1) chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1.L$0;
                    ResultKt.throwOnFailure($result);
                    long arg0$iv4 = anonymousClass2.$listState.getLayoutInfo().mo955getViewportSizeYbymL2g();
                    viewport = (int) (4294967295L & arg0$iv4);
                    if (viewport > 0) {
                        chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1.L$0 = null;
                        chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1.label = 3;
                        if (ScrollExtensionsKt.scrollBy(anonymousClass2.$listState, -(viewport * 0.6f), chatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$emit$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                case 3:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
            return emit((ChatSearchMatch) value, (Continuation<? super Unit>) $completion);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Integer emit$lazyIndex(LazyListState listState, MutableState<List<FlatChatItem>> mutableState, String key) {
            Object element$iv;
            Integer num;
            Integer numValueOf;
            List $this$indexOfFirst$iv = ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$22(mutableState);
            int index$iv = 0;
            Iterator it = $this$indexOfFirst$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    index$iv = -1;
                    break;
                }
                Object item$iv = it.next();
                if (Intrinsics.areEqual(((FlatChatItem) item$iv).getKey(), key)) {
                    break;
                }
                index$iv++;
            }
            int i = index$iv;
            Integer num2 = null;
            if (i < 0) {
                return null;
            }
            Iterable visibleItemsInfo = listState.getLayoutInfo().getVisibleItemsInfo();
            Iterable $this$firstOrNull$iv = visibleItemsInfo;
            Iterator<T> it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it2.next();
            } while (!Intrinsics.areEqual(((LazyListItemInfo) element$iv).getKey(), key));
            LazyListItemInfo it3 = (LazyListItemInfo) element$iv;
            if (it3 != null) {
                return Integer.valueOf(it3.getIndex());
            }
            int lastFlat = ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$22(mutableState).size() - 1;
            Iterator<T> it4 = visibleItemsInfo.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    num = null;
                    break;
                }
                LazyListItemInfo info = (LazyListItemInfo) it4.next();
                Object key2 = info.getKey();
                Object obj = key2 instanceof String ? (String) key2 : num2;
                if (obj == null) {
                    numValueOf = num2;
                } else {
                    List $this$indexOfFirst$iv2 = ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$22(mutableState);
                    int index$iv2 = 0;
                    Iterator it5 = $this$indexOfFirst$iv2.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            index$iv2 = -1;
                            break;
                        }
                        Object item$iv2 = it5.next();
                        if (Intrinsics.areEqual(((FlatChatItem) item$iv2).getKey(), obj)) {
                            break;
                        }
                        index$iv2++;
                    }
                    int fi = index$iv2;
                    numValueOf = fi < 0 ? null : Integer.valueOf(info.getIndex() - (lastFlat - fi));
                }
                if (numValueOf != null) {
                    num = numValueOf;
                    break;
                }
                num2 = null;
            }
            int lead = num != null ? RangesKt.coerceAtLeast(num.intValue(), 0) : 0;
            return Integer.valueOf((lastFlat - i) + lead);
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ChatScreen.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$1", f = "ChatScreen.kt", i = {}, l = {4454}, m = "invokeSuspend", n = {}, s = {})
        static final class C02301 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
            final /* synthetic */ MutableState<List<FlatChatItem>> $flatItems$delegate;
            final /* synthetic */ String $key;
            final /* synthetic */ LazyListState $listState;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02301(LazyListState lazyListState, MutableState<List<FlatChatItem>> mutableState, String str, Continuation<? super C02301> continuation) {
                super(2, continuation);
                this.$listState = lazyListState;
                this.$flatItems$delegate = mutableState;
                this.$key = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02301(this.$listState, this.$flatItems$delegate, this.$key, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
                return ((C02301) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        final LazyListState lazyListState = this.$listState;
                        final MutableState<List<FlatChatItem>> mutableState = this.$flatItems$delegate;
                        final String str = this.$key;
                        this.label = 1;
                        Object objFirst = FlowKt.first(FlowKt.filterNotNull(SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$6$1$1$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatScreenKt$ChatScreen$50$3$2$1$2$6$1.AnonymousClass1.access$emit$lazyIndex(lazyListState, mutableState, str);
                            }
                        })), this);
                        if (objFirst == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objFirst;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        return $result;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CoroutineScope $this$LaunchedEffect = (CoroutineScope) this.L$0;
                this.label = 1;
                if (this.$chatSearch.getNavigations().collect(new AnonymousClass1(this.$chatSearch, this.$toolFold, $this$LaunchedEffect, this.$listState, this.$flatItems$delegate, this.$userScrolledAway$delegate, this.$lastInterruptMs$delegate), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        throw new KotlinNothingValueException();
    }
}
