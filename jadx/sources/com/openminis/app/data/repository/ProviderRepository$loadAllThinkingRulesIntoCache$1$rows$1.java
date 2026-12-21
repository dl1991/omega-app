package com.openminis.app.data.repository;

import com.openminis.app.data.db.ProviderThinkingRuleEntity;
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

/* JADX INFO: compiled from: ProviderRepository.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/openminis/app/data/db/ProviderThinkingRuleEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.data.repository.ProviderRepository$loadAllThinkingRulesIntoCache$1$rows$1", f = "ProviderRepository.kt", i = {}, l = {2024}, m = "invokeSuspend", n = {}, s = {})
final class ProviderRepository$loadAllThinkingRulesIntoCache$1$rows$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends ProviderThinkingRuleEntity>>, Object> {
    final /* synthetic */ ProviderRepository $this_runCatching;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProviderRepository$loadAllThinkingRulesIntoCache$1$rows$1(ProviderRepository providerRepository, Continuation<? super ProviderRepository$loadAllThinkingRulesIntoCache$1$rows$1> continuation) {
        super(2, continuation);
        this.$this_runCatching = providerRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProviderRepository$loadAllThinkingRulesIntoCache$1$rows$1(this.$this_runCatching, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends ProviderThinkingRuleEntity>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<ProviderThinkingRuleEntity>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<ProviderThinkingRuleEntity>> continuation) {
        return ((ProviderRepository$loadAllThinkingRulesIntoCache$1$rows$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objLoadAllThinkingRules = this.$this_runCatching.providerDao.loadAllThinkingRules(this);
                return objLoadAllThinkingRules == coroutine_suspended ? coroutine_suspended : objLoadAllThinkingRules;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
