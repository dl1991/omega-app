package com.openminis.app.ui.onboarding;

import androidx.compose.runtime.MutableState;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.repository.BackgroundSettingsRepository;
import com.openminis.app.data.repository.ProviderRepository;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OnboardingModelSelectionScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes29.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.onboarding.OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$2$1", f = "OnboardingModelSelectionScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<ModelEntry> $allEntries;
    final /* synthetic */ Set<String> $enabledInstanceIds;
    final /* synthetic */ List<ProviderInstance> $enabledInstances;
    final /* synthetic */ MutableState<String> $failureDetail$delegate;
    final /* synthetic */ MutableState<Boolean> $fetchAttempted$delegate;
    final /* synthetic */ MutableState<Boolean> $fetching$delegate;
    final /* synthetic */ ProviderRepository $providerRepository;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ String $timeoutText;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$2$1(List<ModelEntry> list, List<ProviderInstance> list2, ProviderRepository providerRepository, MutableState<Boolean> mutableState, Set<String> set, CoroutineScope coroutineScope, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, String str, Continuation<? super OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$2$1> continuation) {
        super(2, continuation);
        this.$allEntries = list;
        this.$enabledInstances = list2;
        this.$providerRepository = providerRepository;
        this.$fetchAttempted$delegate = mutableState;
        this.$enabledInstanceIds = set;
        this.$scope = coroutineScope;
        this.$fetching$delegate = mutableState2;
        this.$failureDetail$delegate = mutableState3;
        this.$timeoutText = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$2$1(this.$allEntries, this.$enabledInstances, this.$providerRepository, this.$fetchAttempted$delegate, this.$enabledInstanceIds, this.$scope, this.$fetching$delegate, this.$failureDetail$delegate, this.$timeoutText, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                if (OnboardingModelSelectionScreenKt.OnboardingModelSelectionScreen$lambda$15(this.$fetchAttempted$delegate)) {
                    return Unit.INSTANCE;
                }
                if (this.$allEntries.isEmpty()) {
                    OnboardingModelSelectionScreenKt.OnboardingModelSelectionScreen$runBoundedFetch(this.$providerRepository, this.$enabledInstanceIds, this.$scope, this.$fetching$delegate, this.$fetchAttempted$delegate, this.$failureDetail$delegate, this.$timeoutText);
                    return Unit.INSTANCE;
                }
                for (ProviderInstance instance : this.$enabledInstances) {
                    ProviderRepository.triggerAsyncModelReconcile$default(this.$providerRepository, instance.getId(), false, 2, null);
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
