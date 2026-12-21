package com.openminis.app.ui.chat;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SessionMemorySheet.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.SessionMemorySheetKt$SessionMemorySheet$2$1", f = "SessionMemorySheet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class SessionMemorySheetKt$SessionMemorySheet$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $editedContent$delegate;
    final /* synthetic */ MutableState<Boolean> $isEditing$delegate;
    final /* synthetic */ MutableState<MemorySheetMode> $mode$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SessionMemorySheetKt$SessionMemorySheet$2$1(MutableState<Boolean> mutableState, MutableState<MemorySheetMode> mutableState2, MutableState<String> mutableState3, Continuation<? super SessionMemorySheetKt$SessionMemorySheet$2$1> continuation) {
        super(2, continuation);
        this.$isEditing$delegate = mutableState;
        this.$mode$delegate = mutableState2;
        this.$editedContent$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SessionMemorySheetKt$SessionMemorySheet$2$1(this.$isEditing$delegate, this.$mode$delegate, this.$editedContent$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SessionMemorySheetKt$SessionMemorySheet$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String writtenContent;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                if (SessionMemorySheetKt.SessionMemorySheet$lambda$5(this.$isEditing$delegate)) {
                    MutableState<String> mutableState = this.$editedContent$delegate;
                    MemorySheetMode m = SessionMemorySheetKt.SessionMemorySheet$lambda$1(this.$mode$delegate);
                    if (m instanceof MemorySheetMode.AutoFile) {
                        writtenContent = ((MemorySheetMode.AutoFile) m).getContent();
                    } else if (!(m instanceof MemorySheetMode.Write) || (writtenContent = ((MemorySheetMode.Write) m).getRecord().getWrittenContent()) == null) {
                        writtenContent = "";
                    }
                    SessionMemorySheetKt.SessionMemorySheet$lambda$9(mutableState, writtenContent);
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
