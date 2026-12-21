package com.openminis.app.speech.correction;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: VoiceCorrectionEngine.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/speech/correction/CorrectionOutcome;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.speech.correction.VoiceCorrectionEngine$correct$outcome$1", f = "VoiceCorrectionEngine.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
final class VoiceCorrectionEngine$correct$outcome$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CorrectionOutcome>, Object> {
    final /* synthetic */ List<CorrectionCandidate> $candidates;
    final /* synthetic */ ConversationContext $context;
    final /* synthetic */ String $locale;
    final /* synthetic */ String $text;
    int label;
    final /* synthetic */ VoiceCorrectionEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VoiceCorrectionEngine$correct$outcome$1(VoiceCorrectionEngine voiceCorrectionEngine, String str, List<CorrectionCandidate> list, ConversationContext conversationContext, String str2, Continuation<? super VoiceCorrectionEngine$correct$outcome$1> continuation) {
        super(2, continuation);
        this.this$0 = voiceCorrectionEngine;
        this.$text = str;
        this.$candidates = list;
        this.$context = conversationContext;
        this.$locale = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VoiceCorrectionEngine$correct$outcome$1(this.this$0, this.$text, this.$candidates, this.$context, this.$locale, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CorrectionOutcome> continuation) {
        return ((VoiceCorrectionEngine$correct$outcome$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objCorrect = this.this$0.strategy.correct(this.$text, this.$candidates, this.$context, this.$locale, this);
                if (objCorrect == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objCorrect;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
