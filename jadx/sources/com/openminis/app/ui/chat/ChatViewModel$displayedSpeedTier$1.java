package com.openminis.app.ui.chat;

import com.openminis.app.data.SpeedTier;
import com.openminis.app.data.SpeedTiers;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/data/SpeedTier;", "tier", "elig", "Lcom/openminis/app/ui/chat/SpeedEligibility;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatViewModel$displayedSpeedTier$1", f = "ChatViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatViewModel$displayedSpeedTier$1 extends SuspendLambda implements Function3<SpeedTier, SpeedEligibility, Continuation<? super SpeedTier>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    ChatViewModel$displayedSpeedTier$1(Continuation<? super ChatViewModel$displayedSpeedTier$1> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(SpeedTier speedTier, SpeedEligibility speedEligibility, Continuation<? super SpeedTier> continuation) {
        ChatViewModel$displayedSpeedTier$1 chatViewModel$displayedSpeedTier$1 = new ChatViewModel$displayedSpeedTier$1(continuation);
        chatViewModel$displayedSpeedTier$1.L$0 = speedTier;
        chatViewModel$displayedSpeedTier$1.L$1 = speedEligibility;
        return chatViewModel$displayedSpeedTier$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                SpeedTier tier = (SpeedTier) this.L$0;
                SpeedEligibility elig = (SpeedEligibility) this.L$1;
                return SpeedTiers.INSTANCE.displayed(tier, elig.getFast(), elig.getUltrafast());
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
