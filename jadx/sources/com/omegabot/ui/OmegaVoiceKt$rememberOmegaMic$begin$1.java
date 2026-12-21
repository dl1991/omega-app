package com.omegabot.ui;

import android.content.Context;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OmegaVoice.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.ui.OmegaVoiceKt$rememberOmegaMic$begin$1", f = "OmegaVoice.kt", i = {}, l = {241}, m = "invokeSuspend", n = {}, s = {})
final class OmegaVoiceKt$rememberOmegaMic$begin$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ OmegaMicController $c;
    final /* synthetic */ Context $ctx;
    final /* synthetic */ Function1<String, Unit> $onText;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    OmegaVoiceKt$rememberOmegaMic$begin$1(Context context, OmegaMicController omegaMicController, Function1<? super String, Unit> function1, Continuation<? super OmegaVoiceKt$rememberOmegaMic$begin$1> continuation) {
        super(2, continuation);
        this.$ctx = context;
        this.$c = omegaMicController;
        this.$onText = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OmegaVoiceKt$rememberOmegaMic$begin$1(this.$ctx, this.$c, this.$onText, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OmegaVoiceKt$rememberOmegaMic$begin$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (OmegaVoice.INSTANCE.reclaimFocus(this.$ctx, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        OmegaMicController omegaMicController = this.$c;
        OmegaVoice omegaVoice = OmegaVoice.INSTANCE;
        Context context = this.$ctx;
        final OmegaMicController omegaMicController2 = this.$c;
        Function1<? super OmegaVoice.State, Unit> function1 = new Function1() { // from class: com.omegabot.ui.OmegaVoiceKt$rememberOmegaMic$begin$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OmegaVoiceKt$rememberOmegaMic$begin$1.invokeSuspend$lambda$0(omegaMicController2, (OmegaVoice.State) obj);
            }
        };
        final Function1<String, Unit> function2 = this.$onText;
        omegaMicController.setStopper$app_githubDebug(omegaVoice.start(context, function1, new Function2() { // from class: com.omegabot.ui.OmegaVoiceKt$rememberOmegaMic$begin$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return OmegaVoiceKt$rememberOmegaMic$begin$1.invokeSuspend$lambda$1(function2, (String) obj, (OmegaVoice.Engine) obj2);
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(OmegaMicController $c, OmegaVoice.State it) {
        $c.setState$app_githubDebug(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(Function1 $onText, String t, OmegaVoice.Engine engine) {
        $onText.invoke(t);
        return Unit.INSTANCE;
    }
}
