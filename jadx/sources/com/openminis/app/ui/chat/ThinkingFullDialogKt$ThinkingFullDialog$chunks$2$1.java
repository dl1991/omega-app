package com.openminis.app.ui.chat;

import androidx.compose.runtime.ProduceStateScope;
import java.util.List;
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

/* JADX INFO: compiled from: ThinkingFullDialog.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "", "Lcom/openminis/app/ui/chat/ThinkingChunking$Chunk;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ThinkingFullDialogKt$ThinkingFullDialog$chunks$2$1", f = "ThinkingFullDialog.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
final class ThinkingFullDialogKt$ThinkingFullDialog$chunks$2$1 extends SuspendLambda implements Function2<ProduceStateScope<List<? extends ThinkingChunking.Chunk>>, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $content;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ThinkingFullDialogKt$ThinkingFullDialog$chunks$2$1(String str, Continuation<? super ThinkingFullDialogKt$ThinkingFullDialog$chunks$2$1> continuation) {
        super(2, continuation);
        this.$content = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ThinkingFullDialogKt$ThinkingFullDialog$chunks$2$1 thinkingFullDialogKt$ThinkingFullDialog$chunks$2$1 = new ThinkingFullDialogKt$ThinkingFullDialog$chunks$2$1(this.$content, continuation);
        thinkingFullDialogKt$ThinkingFullDialog$chunks$2$1.L$0 = obj;
        return thinkingFullDialogKt$ThinkingFullDialog$chunks$2$1;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(ProduceStateScope<List<ThinkingChunking.Chunk>> produceStateScope, Continuation<? super Unit> continuation) {
        return ((ThinkingFullDialogKt$ThinkingFullDialog$chunks$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(ProduceStateScope<List<? extends ThinkingChunking.Chunk>> produceStateScope, Continuation<? super Unit> continuation) {
        return invoke2((ProduceStateScope<List<ThinkingChunking.Chunk>>) produceStateScope, continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ThinkingFullDialogKt$ThinkingFullDialog$chunks$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ThinkingFullDialog.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/openminis/app/ui/chat/ThinkingChunking$Chunk;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.ThinkingFullDialogKt$ThinkingFullDialog$chunks$2$1$1", f = "ThinkingFullDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends ThinkingChunking.Chunk>>, Object> {
        final /* synthetic */ String $content;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$content = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$content, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends ThinkingChunking.Chunk>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<ThinkingChunking.Chunk>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<ThinkingChunking.Chunk>> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return ThinkingChunking.chunks$default(ThinkingChunking.INSTANCE, this.$content, 0, 0, 6, null);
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
                Object objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), new AnonymousClass1(this.$content, null), this);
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
