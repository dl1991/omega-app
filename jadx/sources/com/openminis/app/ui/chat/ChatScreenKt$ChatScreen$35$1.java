package com.openminis.app.ui.chat;

import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$35$1", f = "ChatScreen.kt", i = {}, l = {2415}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$35$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $childScrollGestureOpen$delegate;
    final /* synthetic */ State<Boolean> $isNearBottom;
    final /* synthetic */ MutableState<Long> $lastChildScrollMs$delegate;
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ ChatToggleAnchor $toggleAnchor;
    final /* synthetic */ Function3<String, Float, Continuation<? super Unit>, Object> $tracedScrollBy;
    final /* synthetic */ Function4<String, Integer, Integer, Continuation<? super Unit>, Object> $tracedScrollToItem;
    final /* synthetic */ MutableState<Boolean> $userScrolledAway$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChatScreenKt$ChatScreen$35$1(LazyListState lazyListState, ChatToggleAnchor chatToggleAnchor, State<Boolean> state, Function4<? super String, ? super Integer, ? super Integer, ? super Continuation<? super Unit>, ? extends Object> function4, Function3<? super String, ? super Float, ? super Continuation<? super Unit>, ? extends Object> function3, MutableState<Boolean> mutableState, MutableState<Long> mutableState2, MutableState<Boolean> mutableState3, Continuation<? super ChatScreenKt$ChatScreen$35$1> continuation) {
        super(2, continuation);
        this.$listState = lazyListState;
        this.$toggleAnchor = chatToggleAnchor;
        this.$isNearBottom = state;
        this.$tracedScrollToItem = function4;
        this.$tracedScrollBy = function3;
        this.$childScrollGestureOpen$delegate = mutableState;
        this.$lastChildScrollMs$delegate = mutableState2;
        this.$userScrolledAway$delegate = mutableState3;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$35$1(this.$listState, this.$toggleAnchor, this.$isNearBottom, this.$tracedScrollToItem, this.$tracedScrollBy, this.$childScrollGestureOpen$delegate, this.$lastChildScrollMs$delegate, this.$userScrolledAway$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                final LazyListState lazyListState = this.$listState;
                this.label = 1;
                if (FlowKt.collectLatest(FlowKt.distinctUntilChanged(SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$35$1$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ChatScreenKt$ChatScreen$35$1.invokeSuspend$lambda$2(lazyListState);
                    }
                })), new AnonymousClass2(this.$listState, this.$toggleAnchor, this.$isNearBottom, this.$tracedScrollToItem, this.$tracedScrollBy, this.$childScrollGestureOpen$delegate, this.$lastChildScrollMs$delegate, this.$userScrolledAway$delegate, null), (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case SendReturnMode.PREF_SEND /* 1 */:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Triple invokeSuspend$lambda$2(LazyListState $listState) {
        int size;
        Object element$iv;
        LazyListItemInfo it;
        LazyListLayoutInfo info = $listState.getLayoutInfo();
        Iterable $this$firstOrNull$iv = info.getVisibleItemsInfo();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            size = 0;
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (LazyListItemInfo) element$iv;
        } while (!(it.getIndex() == 0));
        LazyListItemInfo bottomItem = (LazyListItemInfo) element$iv;
        Integer numValueOf = Integer.valueOf(bottomItem != null ? bottomItem.getSize() : -1);
        for (LazyListItemInfo it3 : info.getVisibleItemsInfo()) {
            size += it3.getSize();
        }
        return new Triple(numValueOf, Integer.valueOf(size), Integer.valueOf(info.getViewportEndOffset()));
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$35$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: ChatScreen.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "<unused var>", "Lkotlin/Triple;", ""}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$35$1$2", f = "ChatScreen.kt", i = {}, l = {2443, 2447}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<Triple<? extends Integer, ? extends Integer, ? extends Integer>, Continuation<? super Unit>, Object> {
        final /* synthetic */ MutableState<Boolean> $childScrollGestureOpen$delegate;
        final /* synthetic */ State<Boolean> $isNearBottom;
        final /* synthetic */ MutableState<Long> $lastChildScrollMs$delegate;
        final /* synthetic */ LazyListState $listState;
        final /* synthetic */ ChatToggleAnchor $toggleAnchor;
        final /* synthetic */ Function3<String, Float, Continuation<? super Unit>, Object> $tracedScrollBy;
        final /* synthetic */ Function4<String, Integer, Integer, Continuation<? super Unit>, Object> $tracedScrollToItem;
        final /* synthetic */ MutableState<Boolean> $userScrolledAway$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(LazyListState lazyListState, ChatToggleAnchor chatToggleAnchor, State<Boolean> state, Function4<? super String, ? super Integer, ? super Integer, ? super Continuation<? super Unit>, ? extends Object> function4, Function3<? super String, ? super Float, ? super Continuation<? super Unit>, ? extends Object> function3, MutableState<Boolean> mutableState, MutableState<Long> mutableState2, MutableState<Boolean> mutableState3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$listState = lazyListState;
            this.$toggleAnchor = chatToggleAnchor;
            this.$isNearBottom = state;
            this.$tracedScrollToItem = function4;
            this.$tracedScrollBy = function3;
            this.$childScrollGestureOpen$delegate = mutableState;
            this.$lastChildScrollMs$delegate = mutableState2;
            this.$userScrolledAway$delegate = mutableState3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$listState, this.$toggleAnchor, this.$isNearBottom, this.$tracedScrollToItem, this.$tracedScrollBy, this.$childScrollGestureOpen$delegate, this.$lastChildScrollMs$delegate, this.$userScrolledAway$delegate, continuation);
        }

        public final Object invoke(Triple<Integer, Integer, Integer> triple, Continuation<? super Unit> continuation) {
            return create(triple, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x00a1  */
        /* JADX WARN: Code duplicated, block: B:37:0x00a6  */
        /* JADX WARN: Code duplicated, block: B:39:0x00a9  */
        /* JADX WARN: Code duplicated, block: B:41:0x00ac  */
        /* JADX WARN: Code duplicated, block: B:43:0x00c0 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:47:0x00d9  */
        /* JADX WARN: Code duplicated, block: B:49:0x00e7  */
        /* JADX WARN: Code duplicated, block: B:50:0x00e9  */
        /* JADX WARN: Code duplicated, block: B:56:0x00f4  */
        /* JADX WARN: Code duplicated, block: B:60:0x0110 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:64:0x00ec A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:68:? A[LOOP:0: B:45:0x00d3->B:68:?, LOOP_END, SYNTHETIC] */
        public final Object invokeSuspend(Object $result) {
            Object element$iv;
            LazyListItemInfo bottomItemNow;
            int bottomOffsetNow;
            Function4<String, Integer, Integer, Continuation<? super Unit>, Object> function4;
            Integer numBoxInt;
            Integer numBoxInt2;
            LazyListItemInfo it;
            LazyListItemInfo bottomNow;
            Function3<String, Float, Continuation<? super Unit>, Object> function3;
            Float fBoxFloat;
            LazyListItemInfo it2;
            boolean z;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object obj = null;
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    boolean childScrolling = ChatNestedScrollFollow.INSTANCE.childScrollActive(ChatScreenKt.ChatScreen$lambda$235(this.$childScrollGestureOpen$delegate), System.currentTimeMillis() - ChatScreenKt.ChatScreen$lambda$238(this.$lastChildScrollMs$delegate));
                    ChatNestedScrollFollow chatNestedScrollFollow = ChatNestedScrollFollow.INSTANCE;
                    boolean zChatScreen$lambda$202 = ChatScreenKt.ChatScreen$lambda$202(this.$userScrolledAway$delegate);
                    boolean zIsScrollInProgress = this.$listState.isScrollInProgress();
                    boolean childScrolling2 = childScrolling;
                    if (!chatNestedScrollFollow.followMaySnap(zChatScreen$lambda$202, zIsScrollInProgress, childScrolling2)) {
                        return Unit.INSTANCE;
                    }
                    if (!this.$toggleAnchor.isBusy() && ((Boolean) this.$isNearBottom.getValue()).booleanValue()) {
                        LazyListLayoutInfo info = this.$listState.getLayoutInfo();
                        Iterable $this$firstOrNull$iv = info.getVisibleItemsInfo();
                        Iterator it3 = $this$firstOrNull$iv.iterator();
                        do {
                            if (it3.hasNext()) {
                                element$iv = it3.next();
                                it = (LazyListItemInfo) element$iv;
                            } else {
                                element$iv = null;
                            }
                            bottomItemNow = (LazyListItemInfo) element$iv;
                            if (bottomItemNow != null) {
                                bottomOffsetNow = bottomItemNow.getOffset();
                            } else {
                                bottomOffsetNow = 0;
                            }
                            if (bottomOffsetNow >= 0) {
                                return Unit.INSTANCE;
                            }
                            function4 = this.$tracedScrollToItem;
                            numBoxInt = Boxing.boxInt(0);
                            numBoxInt2 = Boxing.boxInt(0);
                            this.label = 1;
                            if (function4.invoke("LAYOUT-DRIFT-SNAP", numBoxInt, numBoxInt2, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            LazyListLayoutInfo infoAfter = this.$listState.getLayoutInfo();
                            Iterable $this$firstOrNull$iv2 = infoAfter.getVisibleItemsInfo();
                            for (Object element$iv2 : $this$firstOrNull$iv2) {
                                it2 = (LazyListItemInfo) element$iv2;
                                if (it2.getIndex() == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    obj = element$iv2;
                                    bottomNow = (LazyListItemInfo) obj;
                                    if (bottomNow != null && bottomNow.getOffset() < 0) {
                                        function3 = this.$tracedScrollBy;
                                        fBoxFloat = Boxing.boxFloat(bottomNow.getOffset());
                                        this.label = 2;
                                        if (function3.invoke("LAYOUT-DRIFT-CLIP", fBoxFloat, this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    }
                                    return Unit.INSTANCE;
                                }
                            }
                            bottomNow = (LazyListItemInfo) obj;
                            if (bottomNow != null) {
                                function3 = this.$tracedScrollBy;
                                fBoxFloat = Boxing.boxFloat(bottomNow.getOffset());
                                this.label = 2;
                                if (function3.invoke("LAYOUT-DRIFT-CLIP", fBoxFloat, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            return Unit.INSTANCE;
                        } while (!(it.getIndex() == 0));
                        bottomItemNow = (LazyListItemInfo) element$iv;
                        if (bottomItemNow != null) {
                            bottomOffsetNow = bottomItemNow.getOffset();
                        } else {
                            bottomOffsetNow = 0;
                        }
                        if (bottomOffsetNow >= 0) {
                            return Unit.INSTANCE;
                        }
                        function4 = this.$tracedScrollToItem;
                        numBoxInt = Boxing.boxInt(0);
                        numBoxInt2 = Boxing.boxInt(0);
                        this.label = 1;
                        if (function4.invoke("LAYOUT-DRIFT-SNAP", numBoxInt, numBoxInt2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        LazyListLayoutInfo infoAfter2 = this.$listState.getLayoutInfo();
                        Iterable $this$firstOrNull$iv3 = infoAfter2.getVisibleItemsInfo();
                        while (r6.hasNext()) {
                            it2 = (LazyListItemInfo) element$iv2;
                            if (it2.getIndex() == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                obj = element$iv2;
                                bottomNow = (LazyListItemInfo) obj;
                                if (bottomNow != null) {
                                    function3 = this.$tracedScrollBy;
                                    fBoxFloat = Boxing.boxFloat(bottomNow.getOffset());
                                    this.label = 2;
                                    if (function3.invoke("LAYOUT-DRIFT-CLIP", fBoxFloat, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        }
                        bottomNow = (LazyListItemInfo) obj;
                        if (bottomNow != null) {
                            function3 = this.$tracedScrollBy;
                            fBoxFloat = Boxing.boxFloat(bottomNow.getOffset());
                            this.label = 2;
                            if (function3.invoke("LAYOUT-DRIFT-CLIP", fBoxFloat, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    return Unit.INSTANCE;
                case SendReturnMode.PREF_SEND /* 1 */:
                    ResultKt.throwOnFailure($result);
                    LazyListLayoutInfo infoAfter3 = this.$listState.getLayoutInfo();
                    Iterable $this$firstOrNull$iv4 = infoAfter3.getVisibleItemsInfo();
                    while (r6.hasNext()) {
                        it2 = (LazyListItemInfo) element$iv2;
                        if (it2.getIndex() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            obj = element$iv2;
                            bottomNow = (LazyListItemInfo) obj;
                            if (bottomNow != null) {
                                function3 = this.$tracedScrollBy;
                                fBoxFloat = Boxing.boxFloat(bottomNow.getOffset());
                                this.label = 2;
                                if (function3.invoke("LAYOUT-DRIFT-CLIP", fBoxFloat, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    bottomNow = (LazyListItemInfo) obj;
                    if (bottomNow != null) {
                        function3 = this.$tracedScrollBy;
                        fBoxFloat = Boxing.boxFloat(bottomNow.getOffset());
                        this.label = 2;
                        if (function3.invoke("LAYOUT-DRIFT-CLIP", fBoxFloat, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
