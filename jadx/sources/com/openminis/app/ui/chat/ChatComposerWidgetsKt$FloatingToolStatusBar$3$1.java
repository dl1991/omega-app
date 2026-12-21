package com.openminis.app.ui.chat;

import androidx.compose.runtime.MutableState;
import java.util.List;
import java.util.ListIterator;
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

/* JADX INFO: compiled from: ChatComposerWidgets.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatComposerWidgetsKt$FloatingToolStatusBar$3$1", f = "ChatComposerWidgets.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatComposerWidgetsKt$FloatingToolStatusBar$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Integer> $currentIndex$delegate;
    final /* synthetic */ ToolBlockStatus $currentStatus;
    final /* synthetic */ int $lastIndex;
    final /* synthetic */ List<AssistantBlock> $toolBlocks;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatComposerWidgetsKt$FloatingToolStatusBar$3$1(ToolBlockStatus toolBlockStatus, List<AssistantBlock> list, int i, MutableState<Integer> mutableState, Continuation<? super ChatComposerWidgetsKt$FloatingToolStatusBar$3$1> continuation) {
        super(2, continuation);
        this.$currentStatus = toolBlockStatus;
        this.$toolBlocks = list;
        this.$lastIndex = i;
        this.$currentIndex$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatComposerWidgetsKt$FloatingToolStatusBar$3$1(this.$currentStatus, this.$toolBlocks, this.$lastIndex, this.$currentIndex$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatComposerWidgetsKt$FloatingToolStatusBar$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int newestActive;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                boolean isCurrentActive = this.$currentStatus == ToolBlockStatus.RUNNING || this.$currentStatus == ToolBlockStatus.STREAMING || this.$currentStatus == ToolBlockStatus.PENDING;
                if (!isCurrentActive) {
                    List<AssistantBlock> list = this.$toolBlocks;
                    ListIterator<AssistantBlock> listIterator = list.listIterator(list.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            AssistantBlock it = listIterator.previous();
                            if (it.getToolStatus() == ToolBlockStatus.RUNNING || it.getToolStatus() == ToolBlockStatus.STREAMING || it.getToolStatus() == ToolBlockStatus.PENDING) {
                                newestActive = listIterator.nextIndex();
                            }
                        } else {
                            newestActive = -1;
                        }
                    }
                    MutableState<Integer> mutableState = this.$currentIndex$delegate;
                    if (newestActive < 0) {
                        int newestActive2 = this.$lastIndex;
                        newestActive = RangesKt.coerceAtLeast(newestActive2, 0);
                    }
                    ChatComposerWidgetsKt.FloatingToolStatusBar$lambda$63(mutableState, newestActive);
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
