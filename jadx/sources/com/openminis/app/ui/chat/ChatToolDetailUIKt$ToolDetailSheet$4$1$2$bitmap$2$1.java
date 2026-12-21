package com.openminis.app.ui.chat;

import android.graphics.Bitmap;
import androidx.compose.runtime.ProduceStateScope;
import com.openminis.app.ui.DisplayBitmapLimits;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: ChatToolDetailUI.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Landroid/graphics/Bitmap;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatToolDetailUIKt$ToolDetailSheet$4$1$2$bitmap$2$1", f = "ChatToolDetailUI.kt", i = {}, l = {1071}, m = "invokeSuspend", n = {}, s = {})
final class ChatToolDetailUIKt$ToolDetailSheet$4$1$2$bitmap$2$1 extends SuspendLambda implements Function2<ProduceStateScope<Bitmap>, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $imgPath;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatToolDetailUIKt$ToolDetailSheet$4$1$2$bitmap$2$1(String str, Continuation<? super ChatToolDetailUIKt$ToolDetailSheet$4$1$2$bitmap$2$1> continuation) {
        super(2, continuation);
        this.$imgPath = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChatToolDetailUIKt$ToolDetailSheet$4$1$2$bitmap$2$1 chatToolDetailUIKt$ToolDetailSheet$4$1$2$bitmap$2$1 = new ChatToolDetailUIKt$ToolDetailSheet$4$1$2$bitmap$2$1(this.$imgPath, continuation);
        chatToolDetailUIKt$ToolDetailSheet$4$1$2$bitmap$2$1.L$0 = obj;
        return chatToolDetailUIKt$ToolDetailSheet$4$1$2$bitmap$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<Bitmap> produceStateScope, Continuation<? super Unit> continuation) {
        return ((ChatToolDetailUIKt$ToolDetailSheet$4$1$2$bitmap$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatToolDetailUIKt$ToolDetailSheet$4$1$2$bitmap$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatToolDetailUI.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.ChatToolDetailUIKt$ToolDetailSheet$4$1$2$bitmap$2$1$1", f = "ChatToolDetailUI.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
        final /* synthetic */ String $imgPath;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$imgPath = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$imgPath, continuation);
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
                    File f = new File(this.$imgPath);
                    if (!f.exists()) {
                        return null;
                    }
                    DisplayBitmapLimits displayBitmapLimits = DisplayBitmapLimits.INSTANCE;
                    String absolutePath = f.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    return DisplayBitmapLimits.decodeFileBounded$default(displayBitmapLimits, absolutePath, 0, 2, null);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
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
                bitmap = null;
                if (this.$imgPath != null) {
                    this.L$0 = produceStateScope;
                    this.label = 1;
                    Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$imgPath, null), this);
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
}
