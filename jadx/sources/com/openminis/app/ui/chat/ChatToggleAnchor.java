package com.openminis.app.ui.chat;

import android.os.SystemClock;
import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ToggleAnchor.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001:\u00015B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u001aJ\u001c\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'J\u0014\u0010)\u001a\u00020\u001f2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'J&\u0010*\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020%2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0082@¢\u0006\u0002\u0010.J\u0016\u0010/\u001a\u00020\u001f2\u0006\u00100\u001a\u00020,2\u0006\u00101\u001a\u00020,J\u0018\u00102\u001a\u00020\u001f2\b\u00103\u001a\u0004\u0018\u00010\bH\u0086@¢\u0006\u0002\u00104R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u001b\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001dR\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/openminis/app/ui/chat/ChatToggleAnchor;", "", "listState", "Landroidx/compose/foundation/lazy/LazyListState;", "<init>", "(Landroidx/compose/foundation/lazy/LazyListState;)V", "listCoords", "Lkotlin/Function0;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "getListCoords", "()Lkotlin/jvm/functions/Function0;", "setListCoords", "(Lkotlin/jvm/functions/Function0;)V", "bottomInsetPx", "", "getBottomInsetPx", "()F", "setBottomInsetPx", "(F)V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "setScope", "(Lkotlinx/coroutines/CoroutineScope;)V", "busyUntilMs", "", "isBusy", "", "()Z", "markBusy", "", "forMs", "pendingRow", "Lcom/openminis/app/ui/chat/ChatToggleAnchor$PendingRow;", "captureRow", "key", "", "rows", "", "Lcom/openminis/app/ui/chat/FlatChatItem;", "restoreRow", "revealRows", "index", "", "added", "(Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "keepTop", "oldHeight", "newHeight", "reveal", "card", "(Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "PendingRow", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatToggleAnchor {
    public static final int $stable = 8;
    private float bottomInsetPx;
    private volatile long busyUntilMs;
    private Function0<? extends LayoutCoordinates> listCoords;
    private final LazyListState listState;
    private PendingRow pendingRow;
    private CoroutineScope scope;

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatToggleAnchor$revealRows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ToggleAnchor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.ChatToggleAnchor", f = "ToggleAnchor.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {128, 129, 142}, m = "revealRows", n = {"this", "key", "index", "added", "this", "key", "index", "added"}, s = {"L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1"})
    static final class C17481 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C17481(Continuation<? super C17481> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatToggleAnchor.this.revealRows(null, 0, 0, this);
        }
    }

    public ChatToggleAnchor(LazyListState listState) {
        Intrinsics.checkNotNullParameter(listState, "listState");
        this.listState = listState;
        this.listCoords = new Function0() { // from class: com.openminis.app.ui.chat.ChatToggleAnchor$listCoords$1
            @Override // kotlin.jvm.functions.Function0
            public final Void invoke() {
                return null;
            }
        };
    }

    public final Function0<LayoutCoordinates> getListCoords() {
        return this.listCoords;
    }

    public final void setListCoords(Function0<? extends LayoutCoordinates> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.listCoords = function0;
    }

    public final float getBottomInsetPx() {
        return this.bottomInsetPx;
    }

    public final void setBottomInsetPx(float f) {
        this.bottomInsetPx = f;
    }

    public final CoroutineScope getScope() {
        return this.scope;
    }

    public final void setScope(CoroutineScope coroutineScope) {
        this.scope = coroutineScope;
    }

    public final boolean isBusy() {
        return SystemClock.uptimeMillis() < this.busyUntilMs;
    }

    public static /* synthetic */ void markBusy$default(ChatToggleAnchor chatToggleAnchor, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 450;
        }
        chatToggleAnchor.markBusy(j);
    }

    public final void markBusy(long forMs) {
        this.busyUntilMs = Math.max(this.busyUntilMs, SystemClock.uptimeMillis() + forMs);
    }

    /* JADX INFO: compiled from: ToggleAnchor.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/ui/chat/ChatToggleAnchor$PendingRow;", "", "key", "", "offset", "", "leading", "size", "<init>", "(Ljava/lang/String;III)V", "getKey", "()Ljava/lang/String;", "getOffset", "()I", "getLeading", "getSize", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class PendingRow {
        private final String key;
        private final int leading;
        private final int offset;
        private final int size;

        public PendingRow(String key, int offset, int leading, int size) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.key = key;
            this.offset = offset;
            this.leading = leading;
            this.size = size;
        }

        public final String getKey() {
            return this.key;
        }

        public final int getLeading() {
            return this.leading;
        }

        public final int getOffset() {
            return this.offset;
        }

        public final int getSize() {
            return this.size;
        }
    }

    public final void captureRow(String key, List<? extends FlatChatItem> rows) {
        Object element$iv;
        LazyListItemInfo it;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(rows, "rows");
        Iterable $this$firstOrNull$iv = this.listState.getLayoutInfo().getVisibleItemsInfo();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            } else {
                element$iv = it2.next();
                it = (LazyListItemInfo) element$iv;
            }
        } while (!Intrinsics.areEqual(it.getKey(), key));
        LazyListItemInfo info = (LazyListItemInfo) element$iv;
        if (info == null) {
            return;
        }
        int index$iv = 0;
        Iterator<? extends FlatChatItem> it3 = rows.iterator();
        while (true) {
            if (it3.hasNext()) {
                Object item$iv = it3.next();
                FlatChatItem it4 = (FlatChatItem) item$iv;
                if (Intrinsics.areEqual(it4.getKey(), key)) {
                    break;
                } else {
                    index$iv++;
                }
            } else {
                index$iv = -1;
                break;
            }
        }
        int pos = index$iv;
        if (pos < 0) {
            return;
        }
        this.pendingRow = new PendingRow(key, info.getOffset(), ToggleAnchorMath.INSTANCE.leadingCount(info.getIndex(), pos, rows.size()), rows.size());
    }

    public final void restoreRow(List<? extends FlatChatItem> rows) {
        int index;
        CoroutineScope coroutineScope;
        Intrinsics.checkNotNullParameter(rows, "rows");
        PendingRow p = this.pendingRow;
        if (p == null) {
            return;
        }
        this.pendingRow = null;
        int index$iv = 0;
        Iterator<? extends FlatChatItem> it = rows.iterator();
        while (true) {
            if (it.hasNext()) {
                Object item$iv = it.next();
                FlatChatItem it2 = (FlatChatItem) item$iv;
                if (Intrinsics.areEqual(it2.getKey(), p.getKey())) {
                    break;
                } else {
                    index$iv++;
                }
            } else {
                index$iv = -1;
                break;
            }
        }
        int pos = index$iv;
        if (pos >= 0 && (index = ToggleAnchorMath.INSTANCE.lazyIndex(pos, rows.size(), p.getLeading())) >= 0) {
            markBusy$default(this, 0L, 1, null);
            this.listState.requestScrollToItem(index, ToggleAnchorMath.INSTANCE.restoreScrollOffset(p.getOffset()));
            int added = rows.size() - p.getSize();
            if (added > 0 && (coroutineScope = this.scope) != null) {
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass1(p, index, added, null), 3, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatToggleAnchor$restoreRow$1, reason: invalid class name */
    /* JADX INFO: compiled from: ToggleAnchor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.ChatToggleAnchor$restoreRow$1", f = "ToggleAnchor.kt", i = {}, l = {123}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $added;
        final /* synthetic */ int $index;
        final /* synthetic */ PendingRow $p;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(PendingRow pendingRow, int i, int i2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$p = pendingRow;
            this.$index = i;
            this.$added = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatToggleAnchor.this.new AnonymousClass1(this.$p, this.$index, this.$added, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (ChatToggleAnchor.this.revealRows(this.$p.getKey(), this.$index, this.$added, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0095 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0096  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:38:0x00de  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:49:0x0102  */
    /* JADX WARN: Code duplicated, block: B:52:0x0128  */
    /* JADX WARN: Code duplicated, block: B:54:0x0145 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object revealRows(String str, int i, int added, Continuation<? super Unit> continuation) {
        C17481 c17481;
        int index;
        String key;
        ChatToggleAnchor chatToggleAnchor;
        int added2;
        Function1 function1;
        ChatToggleAnchor chatToggleAnchor2;
        LazyListLayoutInfo info;
        Iterator it;
        Object element$iv;
        LazyListItemInfo head;
        Iterator it2;
        Object element$iv2;
        LazyListItemInfo last;
        int blockBottom;
        float shift;
        LazyListItemInfo it3;
        boolean z;
        LazyListItemInfo it4;
        if (continuation instanceof C17481) {
            c17481 = (C17481) continuation;
            if ((c17481.label & Integer.MIN_VALUE) != 0) {
                c17481.label -= Integer.MIN_VALUE;
            } else {
                c17481 = new C17481(continuation);
            }
        } else {
            c17481 = new C17481(continuation);
        }
        Object $result = c17481.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c17481.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                index = i;
                key = str;
                Function1 function2 = new Function1() { // from class: com.openminis.app.ui.chat.ChatToggleAnchor$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatToggleAnchor.revealRows$lambda$3(((Long) obj).longValue());
                    }
                };
                c17481.L$0 = this;
                c17481.L$1 = key;
                c17481.I$0 = index;
                c17481.I$1 = added;
                c17481.label = 1;
                if (MonotonicFrameClockKt.withFrameNanos(function2, c17481) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                chatToggleAnchor = this;
                added2 = added;
                function1 = new Function1() { // from class: com.openminis.app.ui.chat.ChatToggleAnchor$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatToggleAnchor.revealRows$lambda$4(((Long) obj).longValue());
                    }
                };
                c17481.L$0 = chatToggleAnchor;
                c17481.L$1 = key;
                c17481.I$0 = index;
                c17481.I$1 = added2;
                c17481.label = 2;
                if (MonotonicFrameClockKt.withFrameNanos(function1, c17481) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                chatToggleAnchor2 = chatToggleAnchor;
                info = chatToggleAnchor2.listState.getLayoutInfo();
                Iterable $this$firstOrNull$iv = info.getVisibleItemsInfo();
                it = $this$firstOrNull$iv.iterator();
                do {
                    if (it.hasNext()) {
                        element$iv = it.next();
                        it4 = (LazyListItemInfo) element$iv;
                    } else {
                        element$iv = null;
                    }
                    head = (LazyListItemInfo) element$iv;
                    if (head == null) {
                        return Unit.INSTANCE;
                    }
                    Iterable $this$firstOrNull$iv2 = info.getVisibleItemsInfo();
                    it2 = $this$firstOrNull$iv2.iterator();
                    do {
                        if (it2.hasNext()) {
                            element$iv2 = it2.next();
                            it3 = (LazyListItemInfo) element$iv2;
                            if (it3.getIndex() == index - added2) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            element$iv2 = null;
                        }
                        last = (LazyListItemInfo) element$iv2;
                        if (last != null) {
                            blockBottom = last.getOffset();
                        } else {
                            blockBottom = -1073741824;
                        }
                        shift = ToggleAnchorMath.INSTANCE.revealShift(-(head.getOffset() + head.getSize()), -blockBottom, -(info.getViewportEndOffset() - info.getAfterContentPadding()), 0.0f);
                        if (shift > 0.0f) {
                            markBusy$default(chatToggleAnchor2, 0L, 1, null);
                            c17481.L$0 = null;
                            c17481.L$1 = null;
                            c17481.label = 3;
                            if (ScrollExtensionsKt.animateScrollBy$default(chatToggleAnchor2.listState, -shift, null, c17481, 2, null) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        return Unit.INSTANCE;
                    } while (!z);
                    last = (LazyListItemInfo) element$iv2;
                    if (last != null) {
                        blockBottom = last.getOffset();
                    } else {
                        blockBottom = -1073741824;
                    }
                    shift = ToggleAnchorMath.INSTANCE.revealShift(-(head.getOffset() + head.getSize()), -blockBottom, -(info.getViewportEndOffset() - info.getAfterContentPadding()), 0.0f);
                    if (shift > 0.0f) {
                        markBusy$default(chatToggleAnchor2, 0L, 1, null);
                        c17481.L$0 = null;
                        c17481.L$1 = null;
                        c17481.label = 3;
                        if (ScrollExtensionsKt.animateScrollBy$default(chatToggleAnchor2.listState, -shift, null, c17481, 2, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                } while (!Intrinsics.areEqual(it4.getKey(), key));
                head = (LazyListItemInfo) element$iv;
                if (head == null) {
                    return Unit.INSTANCE;
                }
                Iterable $this$firstOrNull$iv3 = info.getVisibleItemsInfo();
                it2 = $this$firstOrNull$iv3.iterator();
                do {
                    if (it2.hasNext()) {
                        element$iv2 = it2.next();
                        it3 = (LazyListItemInfo) element$iv2;
                        if (it3.getIndex() == index - added2) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        element$iv2 = null;
                    }
                    last = (LazyListItemInfo) element$iv2;
                    if (last != null) {
                        blockBottom = last.getOffset();
                    } else {
                        blockBottom = -1073741824;
                    }
                    shift = ToggleAnchorMath.INSTANCE.revealShift(-(head.getOffset() + head.getSize()), -blockBottom, -(info.getViewportEndOffset() - info.getAfterContentPadding()), 0.0f);
                    if (shift > 0.0f) {
                        markBusy$default(chatToggleAnchor2, 0L, 1, null);
                        c17481.L$0 = null;
                        c17481.L$1 = null;
                        c17481.label = 3;
                        if (ScrollExtensionsKt.animateScrollBy$default(chatToggleAnchor2.listState, -shift, null, c17481, 2, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                } while (!z);
                last = (LazyListItemInfo) element$iv2;
                if (last != null) {
                    blockBottom = last.getOffset();
                } else {
                    blockBottom = -1073741824;
                }
                shift = ToggleAnchorMath.INSTANCE.revealShift(-(head.getOffset() + head.getSize()), -blockBottom, -(info.getViewportEndOffset() - info.getAfterContentPadding()), 0.0f);
                if (shift > 0.0f) {
                    markBusy$default(chatToggleAnchor2, 0L, 1, null);
                    c17481.L$0 = null;
                    c17481.L$1 = null;
                    c17481.label = 3;
                    if (ScrollExtensionsKt.animateScrollBy$default(chatToggleAnchor2.listState, -shift, null, c17481, 2, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            case 1:
                added2 = c17481.I$1;
                index = c17481.I$0;
                key = (String) c17481.L$1;
                chatToggleAnchor = (ChatToggleAnchor) c17481.L$0;
                ResultKt.throwOnFailure($result);
                function1 = new Function1() { // from class: com.openminis.app.ui.chat.ChatToggleAnchor$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatToggleAnchor.revealRows$lambda$4(((Long) obj).longValue());
                    }
                };
                c17481.L$0 = chatToggleAnchor;
                c17481.L$1 = key;
                c17481.I$0 = index;
                c17481.I$1 = added2;
                c17481.label = 2;
                if (MonotonicFrameClockKt.withFrameNanos(function1, c17481) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                chatToggleAnchor2 = chatToggleAnchor;
                info = chatToggleAnchor2.listState.getLayoutInfo();
                Iterable $this$firstOrNull$iv4 = info.getVisibleItemsInfo();
                it = $this$firstOrNull$iv4.iterator();
                do {
                    if (it.hasNext()) {
                        element$iv = it.next();
                        it4 = (LazyListItemInfo) element$iv;
                    } else {
                        element$iv = null;
                    }
                    head = (LazyListItemInfo) element$iv;
                    if (head == null) {
                        return Unit.INSTANCE;
                    }
                    Iterable $this$firstOrNull$iv5 = info.getVisibleItemsInfo();
                    it2 = $this$firstOrNull$iv5.iterator();
                    do {
                        if (it2.hasNext()) {
                            element$iv2 = it2.next();
                            it3 = (LazyListItemInfo) element$iv2;
                            if (it3.getIndex() == index - added2) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            element$iv2 = null;
                        }
                        last = (LazyListItemInfo) element$iv2;
                        if (last != null) {
                            blockBottom = last.getOffset();
                        } else {
                            blockBottom = -1073741824;
                        }
                        shift = ToggleAnchorMath.INSTANCE.revealShift(-(head.getOffset() + head.getSize()), -blockBottom, -(info.getViewportEndOffset() - info.getAfterContentPadding()), 0.0f);
                        if (shift > 0.0f) {
                            markBusy$default(chatToggleAnchor2, 0L, 1, null);
                            c17481.L$0 = null;
                            c17481.L$1 = null;
                            c17481.label = 3;
                            if (ScrollExtensionsKt.animateScrollBy$default(chatToggleAnchor2.listState, -shift, null, c17481, 2, null) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        return Unit.INSTANCE;
                    } while (!z);
                    last = (LazyListItemInfo) element$iv2;
                    if (last != null) {
                        blockBottom = last.getOffset();
                    } else {
                        blockBottom = -1073741824;
                    }
                    shift = ToggleAnchorMath.INSTANCE.revealShift(-(head.getOffset() + head.getSize()), -blockBottom, -(info.getViewportEndOffset() - info.getAfterContentPadding()), 0.0f);
                    if (shift > 0.0f) {
                        markBusy$default(chatToggleAnchor2, 0L, 1, null);
                        c17481.L$0 = null;
                        c17481.L$1 = null;
                        c17481.label = 3;
                        if (ScrollExtensionsKt.animateScrollBy$default(chatToggleAnchor2.listState, -shift, null, c17481, 2, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                } while (!Intrinsics.areEqual(it4.getKey(), key));
                head = (LazyListItemInfo) element$iv;
                if (head == null) {
                    return Unit.INSTANCE;
                }
                Iterable $this$firstOrNull$iv6 = info.getVisibleItemsInfo();
                it2 = $this$firstOrNull$iv6.iterator();
                do {
                    if (it2.hasNext()) {
                        element$iv2 = it2.next();
                        it3 = (LazyListItemInfo) element$iv2;
                        if (it3.getIndex() == index - added2) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        element$iv2 = null;
                    }
                    last = (LazyListItemInfo) element$iv2;
                    if (last != null) {
                        blockBottom = last.getOffset();
                    } else {
                        blockBottom = -1073741824;
                    }
                    shift = ToggleAnchorMath.INSTANCE.revealShift(-(head.getOffset() + head.getSize()), -blockBottom, -(info.getViewportEndOffset() - info.getAfterContentPadding()), 0.0f);
                    if (shift > 0.0f) {
                        markBusy$default(chatToggleAnchor2, 0L, 1, null);
                        c17481.L$0 = null;
                        c17481.L$1 = null;
                        c17481.label = 3;
                        if (ScrollExtensionsKt.animateScrollBy$default(chatToggleAnchor2.listState, -shift, null, c17481, 2, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                } while (!z);
                last = (LazyListItemInfo) element$iv2;
                if (last != null) {
                    blockBottom = last.getOffset();
                } else {
                    blockBottom = -1073741824;
                }
                shift = ToggleAnchorMath.INSTANCE.revealShift(-(head.getOffset() + head.getSize()), -blockBottom, -(info.getViewportEndOffset() - info.getAfterContentPadding()), 0.0f);
                if (shift > 0.0f) {
                    markBusy$default(chatToggleAnchor2, 0L, 1, null);
                    c17481.L$0 = null;
                    c17481.L$1 = null;
                    c17481.label = 3;
                    if (ScrollExtensionsKt.animateScrollBy$default(chatToggleAnchor2.listState, -shift, null, c17481, 2, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            case 2:
                added2 = c17481.I$1;
                index = c17481.I$0;
                key = (String) c17481.L$1;
                ChatToggleAnchor chatToggleAnchor3 = (ChatToggleAnchor) c17481.L$0;
                ResultKt.throwOnFailure($result);
                chatToggleAnchor2 = chatToggleAnchor3;
                info = chatToggleAnchor2.listState.getLayoutInfo();
                Iterable $this$firstOrNull$iv7 = info.getVisibleItemsInfo();
                it = $this$firstOrNull$iv7.iterator();
                do {
                    if (it.hasNext()) {
                        element$iv = it.next();
                        it4 = (LazyListItemInfo) element$iv;
                    } else {
                        element$iv = null;
                    }
                    head = (LazyListItemInfo) element$iv;
                    if (head == null) {
                        return Unit.INSTANCE;
                    }
                    Iterable $this$firstOrNull$iv8 = info.getVisibleItemsInfo();
                    it2 = $this$firstOrNull$iv8.iterator();
                    do {
                        if (it2.hasNext()) {
                            element$iv2 = it2.next();
                            it3 = (LazyListItemInfo) element$iv2;
                            if (it3.getIndex() == index - added2) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            element$iv2 = null;
                        }
                        last = (LazyListItemInfo) element$iv2;
                        if (last != null) {
                            blockBottom = last.getOffset();
                        } else {
                            blockBottom = -1073741824;
                        }
                        shift = ToggleAnchorMath.INSTANCE.revealShift(-(head.getOffset() + head.getSize()), -blockBottom, -(info.getViewportEndOffset() - info.getAfterContentPadding()), 0.0f);
                        if (shift > 0.0f) {
                            markBusy$default(chatToggleAnchor2, 0L, 1, null);
                            c17481.L$0 = null;
                            c17481.L$1 = null;
                            c17481.label = 3;
                            if (ScrollExtensionsKt.animateScrollBy$default(chatToggleAnchor2.listState, -shift, null, c17481, 2, null) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        return Unit.INSTANCE;
                    } while (!z);
                    last = (LazyListItemInfo) element$iv2;
                    if (last != null) {
                        blockBottom = last.getOffset();
                    } else {
                        blockBottom = -1073741824;
                    }
                    shift = ToggleAnchorMath.INSTANCE.revealShift(-(head.getOffset() + head.getSize()), -blockBottom, -(info.getViewportEndOffset() - info.getAfterContentPadding()), 0.0f);
                    if (shift > 0.0f) {
                        markBusy$default(chatToggleAnchor2, 0L, 1, null);
                        c17481.L$0 = null;
                        c17481.L$1 = null;
                        c17481.label = 3;
                        if (ScrollExtensionsKt.animateScrollBy$default(chatToggleAnchor2.listState, -shift, null, c17481, 2, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                } while (!Intrinsics.areEqual(it4.getKey(), key));
                head = (LazyListItemInfo) element$iv;
                if (head == null) {
                    return Unit.INSTANCE;
                }
                Iterable $this$firstOrNull$iv9 = info.getVisibleItemsInfo();
                it2 = $this$firstOrNull$iv9.iterator();
                do {
                    if (it2.hasNext()) {
                        element$iv2 = it2.next();
                        it3 = (LazyListItemInfo) element$iv2;
                        if (it3.getIndex() == index - added2) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        element$iv2 = null;
                    }
                    last = (LazyListItemInfo) element$iv2;
                    if (last != null) {
                        blockBottom = last.getOffset();
                    } else {
                        blockBottom = -1073741824;
                    }
                    shift = ToggleAnchorMath.INSTANCE.revealShift(-(head.getOffset() + head.getSize()), -blockBottom, -(info.getViewportEndOffset() - info.getAfterContentPadding()), 0.0f);
                    if (shift > 0.0f) {
                        markBusy$default(chatToggleAnchor2, 0L, 1, null);
                        c17481.L$0 = null;
                        c17481.L$1 = null;
                        c17481.label = 3;
                        if (ScrollExtensionsKt.animateScrollBy$default(chatToggleAnchor2.listState, -shift, null, c17481, 2, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                } while (!z);
                last = (LazyListItemInfo) element$iv2;
                if (last != null) {
                    blockBottom = last.getOffset();
                } else {
                    blockBottom = -1073741824;
                }
                shift = ToggleAnchorMath.INSTANCE.revealShift(-(head.getOffset() + head.getSize()), -blockBottom, -(info.getViewportEndOffset() - info.getAfterContentPadding()), 0.0f);
                if (shift > 0.0f) {
                    markBusy$default(chatToggleAnchor2, 0L, 1, null);
                    c17481.L$0 = null;
                    c17481.L$1 = null;
                    c17481.label = 3;
                    if (ScrollExtensionsKt.animateScrollBy$default(chatToggleAnchor2.listState, -shift, null, c17481, 2, null) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit revealRows$lambda$3(long it) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit revealRows$lambda$4(long it) {
        return Unit.INSTANCE;
    }

    public final void keepTop(int oldHeight, int newHeight) {
        markBusy$default(this, 0L, 1, null);
        float d = ToggleAnchorMath.INSTANCE.keepTopScroll(oldHeight, newHeight);
        if (!(d == 0.0f)) {
            this.listState.dispatchRawDelta(d);
        }
    }

    public final Object reveal(LayoutCoordinates card, Continuation<? super Unit> continuation) {
        LayoutCoordinates list = this.listCoords.invoke();
        if (list == null) {
            return Unit.INSTANCE;
        }
        if (card == null || !card.isAttached() || !list.isAttached()) {
            return Unit.INSTANCE;
        }
        Rect box = list.localBoundingBoxOf(card, false);
        ToggleAnchorMath toggleAnchorMath = ToggleAnchorMath.INSTANCE;
        float top = box.getTop();
        float bottom = box.getBottom();
        long arg0$iv = list.mo6629getSizeYbymL2g();
        float shift = toggleAnchorMath.revealShift(top, bottom, 0.0f, ((int) (4294967295L & arg0$iv)) - this.bottomInsetPx);
        if (shift <= 0.0f) {
            return Unit.INSTANCE;
        }
        markBusy$default(this, 0L, 1, null);
        Object objAnimateScrollBy$default = ScrollExtensionsKt.animateScrollBy$default(this.listState, -shift, null, continuation, 2, null);
        return objAnimateScrollBy$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnimateScrollBy$default : Unit.INSTANCE;
    }
}
