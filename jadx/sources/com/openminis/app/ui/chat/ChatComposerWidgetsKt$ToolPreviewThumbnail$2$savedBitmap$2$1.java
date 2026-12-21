package com.openminis.app.ui.chat;

import android.graphics.Bitmap;
import androidx.compose.runtime.ProduceStateScope;
import com.openminis.app.ui.DisplayBitmapLimits;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: ChatComposerWidgets.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Landroid/graphics/Bitmap;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatComposerWidgetsKt$ToolPreviewThumbnail$2$savedBitmap$2$1", f = "ChatComposerWidgets.kt", i = {}, l = {911}, m = "invokeSuspend", n = {}, s = {})
final class ChatComposerWidgetsKt$ToolPreviewThumbnail$2$savedBitmap$2$1 extends SuspendLambda implements Function2<ProduceStateScope<Bitmap>, Continuation<? super Unit>, Object> {
    final /* synthetic */ AssistantBlock $block;
    final /* synthetic */ String $fallbackImagePath;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatComposerWidgetsKt$ToolPreviewThumbnail$2$savedBitmap$2$1(AssistantBlock assistantBlock, String str, Continuation<? super ChatComposerWidgetsKt$ToolPreviewThumbnail$2$savedBitmap$2$1> continuation) {
        super(2, continuation);
        this.$block = assistantBlock;
        this.$fallbackImagePath = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChatComposerWidgetsKt$ToolPreviewThumbnail$2$savedBitmap$2$1 chatComposerWidgetsKt$ToolPreviewThumbnail$2$savedBitmap$2$1 = new ChatComposerWidgetsKt$ToolPreviewThumbnail$2$savedBitmap$2$1(this.$block, this.$fallbackImagePath, continuation);
        chatComposerWidgetsKt$ToolPreviewThumbnail$2$savedBitmap$2$1.L$0 = obj;
        return chatComposerWidgetsKt$ToolPreviewThumbnail$2$savedBitmap$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<Bitmap> produceStateScope, Continuation<? super Unit> continuation) {
        return ((ChatComposerWidgetsKt$ToolPreviewThumbnail$2$savedBitmap$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        ProduceStateScope produceStateScope;
        Bitmap bitmap;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                produceStateScope = (ProduceStateScope) this.L$0;
                String path = this.$block.getImageFilePath();
                if (path == null) {
                    path = this.$fallbackImagePath;
                }
                bitmap = null;
                if (path != null) {
                    this.L$0 = produceStateScope;
                    this.label = 1;
                    Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(path, null), this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objWithContext;
                    bitmap = (Bitmap) $result;
                }
                produceStateScope.setValue(bitmap);
                return Unit.INSTANCE;
            case 1:
                ProduceStateScope produceStateScope2 = (ProduceStateScope) this.L$0;
                ResultKt.throwOnFailure($result);
                produceStateScope = produceStateScope2;
                bitmap = (Bitmap) $result;
                produceStateScope.setValue(bitmap);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatComposerWidgetsKt$ToolPreviewThumbnail$2$savedBitmap$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatComposerWidgets.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.ChatComposerWidgetsKt$ToolPreviewThumbnail$2$savedBitmap$2$1$1", f = "ChatComposerWidgets.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
        final /* synthetic */ String $path;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$path = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$path, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return DisplayBitmapLimits.INSTANCE.decodeFileBounded(this.$path, 512);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
