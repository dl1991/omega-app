package com.openminis.app.ui.chat;

import android.graphics.Bitmap;
import androidx.compose.runtime.ProduceStateScope;
import com.openminis.app.tools.BrowserUseTool;
import com.openminis.app.ui.DisplayBitmapLimits;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: ChatToolDetailUI.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Landroid/graphics/Bitmap;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatToolDetailUIKt$ToolDetailSheet$4$1$2$savedBitmap$3$1", f = "ChatToolDetailUI.kt", i = {}, l = {880}, m = "invokeSuspend", n = {}, s = {})
final class ChatToolDetailUIKt$ToolDetailSheet$4$1$2$savedBitmap$3$1 extends SuspendLambda implements Function2<ProduceStateScope<Bitmap>, Continuation<? super Unit>, Object> {
    final /* synthetic */ AssistantBlock $block;
    final /* synthetic */ List<AssistantBlock> $toolBlocks;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatToolDetailUIKt$ToolDetailSheet$4$1$2$savedBitmap$3$1(AssistantBlock assistantBlock, List<AssistantBlock> list, Continuation<? super ChatToolDetailUIKt$ToolDetailSheet$4$1$2$savedBitmap$3$1> continuation) {
        super(2, continuation);
        this.$block = assistantBlock;
        this.$toolBlocks = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChatToolDetailUIKt$ToolDetailSheet$4$1$2$savedBitmap$3$1 chatToolDetailUIKt$ToolDetailSheet$4$1$2$savedBitmap$3$1 = new ChatToolDetailUIKt$ToolDetailSheet$4$1$2$savedBitmap$3$1(this.$block, this.$toolBlocks, continuation);
        chatToolDetailUIKt$ToolDetailSheet$4$1$2$savedBitmap$3$1.L$0 = obj;
        return chatToolDetailUIKt$ToolDetailSheet$4$1$2$savedBitmap$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<Bitmap> produceStateScope, Continuation<? super Unit> continuation) {
        return ((ChatToolDetailUIKt$ToolDetailSheet$4$1$2$savedBitmap$3$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatToolDetailUIKt$ToolDetailSheet$4$1$2$savedBitmap$3$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatToolDetailUI.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.ChatToolDetailUIKt$ToolDetailSheet$4$1$2$savedBitmap$3$1$1", f = "ChatToolDetailUI.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
        final /* synthetic */ AssistantBlock $block;
        final /* synthetic */ List<AssistantBlock> $toolBlocks;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(AssistantBlock assistantBlock, List<AssistantBlock> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$block = assistantBlock;
            this.$toolBlocks = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$block, this.$toolBlocks, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Bitmap bitmapDecodeFileBounded$default;
            Bitmap bitmapDecodeFileBounded$default2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    String path = this.$block.getImageFilePath();
                    Bitmap bitmap = null;
                    if (path == null || (bitmapDecodeFileBounded$default2 = DisplayBitmapLimits.decodeFileBounded$default(DisplayBitmapLimits.INSTANCE, path, 0, 2, null)) == null) {
                        List<AssistantBlock> list = this.$toolBlocks;
                        AssistantBlock assistantBlock = this.$block;
                        int index$iv = 0;
                        Iterator<AssistantBlock> it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object item$iv = it.next();
                                AssistantBlock it2 = (AssistantBlock) item$iv;
                                if (!Intrinsics.areEqual(it2.getId(), assistantBlock.getId())) {
                                    index$iv++;
                                }
                            } else {
                                index$iv = -1;
                            }
                        }
                        int blockIdx = index$iv;
                        if (blockIdx > 0) {
                            Iterator<Integer> it3 = RangesKt.downTo(blockIdx - 1, 0).iterator();
                            while (it3.hasNext()) {
                                int i = ((IntIterator) it3).nextInt();
                                AssistantBlock prev = list.get(i);
                                if (Intrinsics.areEqual(prev.getToolName(), BrowserUseTool.NAME) && prev.getImageFilePath() != null) {
                                    bitmapDecodeFileBounded$default = DisplayBitmapLimits.decodeFileBounded$default(DisplayBitmapLimits.INSTANCE, prev.getImageFilePath(), 0, 2, null);
                                } else {
                                    bitmapDecodeFileBounded$default = null;
                                }
                                if (bitmapDecodeFileBounded$default != null) {
                                    bitmap = bitmapDecodeFileBounded$default;
                                }
                            }
                        }
                        return bitmap;
                    }
                    return bitmapDecodeFileBounded$default2;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        ProduceStateScope $this$produceState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                $this$produceState = (ProduceStateScope) this.L$0;
                this.L$0 = $this$produceState;
                this.label = 1;
                Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$block, this.$toolBlocks, null), this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objWithContext;
                break;
            case 1:
                ProduceStateScope produceStateScope = (ProduceStateScope) this.L$0;
                ResultKt.throwOnFailure($result);
                $this$produceState = produceStateScope;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        $this$produceState.setValue($result);
        return Unit.INSTANCE;
    }
}
