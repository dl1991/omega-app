package com.openminis.app.ui.chat.share;

import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.MutableState;
import com.openminis.app.speech.correction.VoiceCorrectionDb;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatShareSelectionScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes31.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$ChatShareSelectionContent$1$1", f = "ChatShareSelectionScreen.kt", i = {0}, l = {193, 199}, m = "invokeSuspend", n = {"first"}, s = {"I$0"})
final class ChatShareSelectionScreenKt$ChatShareSelectionContent$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<ChatShareCell> $cells;
    final /* synthetic */ float $clearancePx;
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ MutableState<Set<String>> $selection$delegate;
    int I$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatShareSelectionScreenKt$ChatShareSelectionContent$1$1(List<ChatShareCell> list, LazyListState lazyListState, float f, MutableState<Set<String>> mutableState, Continuation<? super ChatShareSelectionScreenKt$ChatShareSelectionContent$1$1> continuation) {
        super(2, continuation);
        this.$cells = list;
        this.$listState = lazyListState;
        this.$clearancePx = f;
        this.$selection$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatShareSelectionScreenKt$ChatShareSelectionContent$1$1(this.$cells, this.$listState, this.$clearancePx, this.$selection$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0089  */
    /* JADX WARN: Code duplicated, block: B:27:0x008b  */
    /* JADX WARN: Code duplicated, block: B:33:0x009e  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x008f A[SYNTHETIC] */
    public final Object invokeSuspend(Object $result) {
        int first;
        Iterator it;
        Object element$iv;
        LazyListItemInfo item;
        int viewport;
        LazyListItemInfo it2;
        boolean z;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                List<ChatShareCell> list = this.$cells;
                MutableState<Set<String>> mutableState = this.$selection$delegate;
                int index$iv = 0;
                Iterator<ChatShareCell> it3 = list.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        Object item$iv = it3.next();
                        ChatShareCell it4 = (ChatShareCell) item$iv;
                        if (!ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$15(mutableState).contains(it4.getId())) {
                            index$iv++;
                        }
                    } else {
                        index$iv = -1;
                    }
                }
                first = index$iv;
                if (first > 0) {
                    this.I$0 = first;
                    this.label = 1;
                    if (LazyListState.scrollToItem$default(this.$listState, first, 0, (Continuation) this, 2, (Object) null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    LazyListLayoutInfo info = this.$listState.getLayoutInfo();
                    Iterable $this$firstOrNull$iv = info.getVisibleItemsInfo();
                    it = $this$firstOrNull$iv.iterator();
                    do {
                        if (it.hasNext()) {
                            element$iv = it.next();
                            it2 = (LazyListItemInfo) element$iv;
                            if (it2.getIndex() == first) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            element$iv = null;
                        }
                        item = (LazyListItemInfo) element$iv;
                        viewport = info.getViewportEndOffset() - info.getViewportStartOffset();
                        if (item != null) {
                            this.label = 2;
                            if (ScrollExtensionsKt.scrollBy(this.$listState, -RangesKt.coerceAtLeast(((viewport - item.getSize()) / 2.0f) - this.$clearancePx, 0.0f), (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } while (!z);
                    item = (LazyListItemInfo) element$iv;
                    viewport = info.getViewportEndOffset() - info.getViewportStartOffset();
                    if (item != null) {
                        this.label = 2;
                        if (ScrollExtensionsKt.scrollBy(this.$listState, -RangesKt.coerceAtLeast(((viewport - item.getSize()) / 2.0f) - this.$clearancePx, 0.0f), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
                return Unit.INSTANCE;
            case VoiceCorrectionDb.SCHEMA_VERSION /* 1 */:
                first = this.I$0;
                ResultKt.throwOnFailure($result);
                LazyListLayoutInfo info2 = this.$listState.getLayoutInfo();
                Iterable $this$firstOrNull$iv2 = info2.getVisibleItemsInfo();
                it = $this$firstOrNull$iv2.iterator();
                do {
                    if (it.hasNext()) {
                        element$iv = it.next();
                        it2 = (LazyListItemInfo) element$iv;
                        if (it2.getIndex() == first) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        element$iv = null;
                    }
                    item = (LazyListItemInfo) element$iv;
                    viewport = info2.getViewportEndOffset() - info2.getViewportStartOffset();
                    if (item != null) {
                        this.label = 2;
                        if (ScrollExtensionsKt.scrollBy(this.$listState, -RangesKt.coerceAtLeast(((viewport - item.getSize()) / 2.0f) - this.$clearancePx, 0.0f), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                } while (!z);
                item = (LazyListItemInfo) element$iv;
                viewport = info2.getViewportEndOffset() - info2.getViewportStartOffset();
                if (item != null) {
                    this.label = 2;
                    if (ScrollExtensionsKt.scrollBy(this.$listState, -RangesKt.coerceAtLeast(((viewport - item.getSize()) / 2.0f) - this.$clearancePx, 0.0f), (Continuation) this) == coroutine_suspended) {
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
