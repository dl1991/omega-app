package com.openminis.app.ui.chat.voice;

import com.openminis.app.speech.correction.ConversationContext;
import com.openminis.app.speech.correction.ScreenContextBuilder;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: InlineVoiceInputPanel.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/speech/correction/ConversationContext;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$InlineVoiceInputPanel$runCorrection$1$convoContext$1", f = "InlineVoiceInputPanel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class InlineVoiceInputPanelKt$InlineVoiceInputPanel$runCorrection$1$convoContext$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ConversationContext>, Object> {
    final /* synthetic */ Function1<ScreenContextBuilder.Snapshot, ConversationContext> $conversationContextProvider;
    final /* synthetic */ ScreenContextBuilder.Snapshot $screenSnapshot;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    InlineVoiceInputPanelKt$InlineVoiceInputPanel$runCorrection$1$convoContext$1(Function1<? super ScreenContextBuilder.Snapshot, ConversationContext> function1, ScreenContextBuilder.Snapshot snapshot, Continuation<? super InlineVoiceInputPanelKt$InlineVoiceInputPanel$runCorrection$1$convoContext$1> continuation) {
        super(2, continuation);
        this.$conversationContextProvider = function1;
        this.$screenSnapshot = snapshot;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InlineVoiceInputPanelKt$InlineVoiceInputPanel$runCorrection$1$convoContext$1 inlineVoiceInputPanelKt$InlineVoiceInputPanel$runCorrection$1$convoContext$1 = new InlineVoiceInputPanelKt$InlineVoiceInputPanel$runCorrection$1$convoContext$1(this.$conversationContextProvider, this.$screenSnapshot, continuation);
        inlineVoiceInputPanelKt$InlineVoiceInputPanel$runCorrection$1$convoContext$1.L$0 = obj;
        return inlineVoiceInputPanelKt$InlineVoiceInputPanel$runCorrection$1$convoContext$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ConversationContext> continuation) {
        return ((InlineVoiceInputPanelKt$InlineVoiceInputPanel$runCorrection$1$convoContext$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM13175constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                Function1<ScreenContextBuilder.Snapshot, ConversationContext> function1 = this.$conversationContextProvider;
                ScreenContextBuilder.Snapshot snapshot = this.$screenSnapshot;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(function1.invoke(snapshot));
                    break;
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                return Result.m13181isFailureimpl(objM13175constructorimpl) ? ConversationContext.INSTANCE.getEMPTY() : objM13175constructorimpl;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
