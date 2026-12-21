package com.openminis.app.ui.settings;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.openminis.app.data.repository.SkillRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MinisSkillsBrowserScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.MinisSkillsBrowserScreenKt$MinisSkillsBrowserScreen$1$2$1$1$1", f = "MinisSkillsBrowserScreen.kt", i = {}, l = {111}, m = "invokeSuspend", n = {}, s = {})
final class MinisSkillsBrowserScreenKt$MinisSkillsBrowserScreen$1$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<String> $currentUrl$delegate;
    final /* synthetic */ MutableState<String> $hudMessage$delegate;
    final /* synthetic */ MutableState<HudState> $hudState$delegate;
    final /* synthetic */ SkillRepository $skillRepository;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MinisSkillsBrowserScreenKt$MinisSkillsBrowserScreen$1$2$1$1$1(Context context, SkillRepository skillRepository, MutableState<String> mutableState, MutableState<HudState> mutableState2, MutableState<String> mutableState3, Continuation<? super MinisSkillsBrowserScreenKt$MinisSkillsBrowserScreen$1$2$1$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$skillRepository = skillRepository;
        this.$currentUrl$delegate = mutableState;
        this.$hudState$delegate = mutableState2;
        this.$hudMessage$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MinisSkillsBrowserScreenKt$MinisSkillsBrowserScreen$1$2$1$1$1(this.$context, this.$skillRepository, this.$currentUrl$delegate, this.$hudState$delegate, this.$hudMessage$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MinisSkillsBrowserScreenKt$MinisSkillsBrowserScreen$1$2$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Context context = this.$context;
                String strMinisSkillsBrowserScreen$lambda$1 = MinisSkillsBrowserScreenKt.MinisSkillsBrowserScreen$lambda$1(this.$currentUrl$delegate);
                SkillRepository skillRepository = this.$skillRepository;
                final MutableState<HudState> mutableState = this.$hudState$delegate;
                final MutableState<String> mutableState2 = this.$hudMessage$delegate;
                this.label = 1;
                if (MinisSkillsBrowserScreenKt.importSkillFromCurrentUrl(context, strMinisSkillsBrowserScreen$lambda$1, skillRepository, new Function2() { // from class: com.openminis.app.ui.settings.MinisSkillsBrowserScreenKt$MinisSkillsBrowserScreen$1$2$1$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MinisSkillsBrowserScreenKt$MinisSkillsBrowserScreen$1$2$1$1$1.invokeSuspend$lambda$0(mutableState, mutableState2, (HudState) obj, (String) obj2);
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(MutableState $hudState$delegate, MutableState $hudMessage$delegate, HudState state, String msg) {
        $hudState$delegate.setValue(state);
        $hudMessage$delegate.setValue(msg);
        return Unit.INSTANCE;
    }
}
