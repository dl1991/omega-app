package com.openminis.app.ui.onboarding;

import androidx.compose.runtime.MutableState;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.repository.BackgroundSettingsRepository;
import com.openminis.app.data.repository.ProviderRepository;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OnboardingModelSelectionScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes29.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.onboarding.OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$runBoundedFetch$1", f = "OnboardingModelSelectionScreen.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {})
final class OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$runBoundedFetch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $failureDetail$delegate;
    final /* synthetic */ MutableState<Boolean> $fetching$delegate;
    final /* synthetic */ ProviderRepository $providerRepository;
    final /* synthetic */ List<ProviderInstance> $targets;
    final /* synthetic */ String $timeoutText;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$runBoundedFetch$1(List<ProviderInstance> list, ProviderRepository providerRepository, String str, MutableState<String> mutableState, MutableState<Boolean> mutableState2, Continuation<? super OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$runBoundedFetch$1> continuation) {
        super(2, continuation);
        this.$targets = list;
        this.$providerRepository = providerRepository;
        this.$timeoutText = str;
        this.$failureDetail$delegate = mutableState;
        this.$fetching$delegate = mutableState2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$runBoundedFetch$1(this.$targets, this.$providerRepository, this.$timeoutText, this.$failureDetail$delegate, this.$fetching$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objRun$default = OnboardingModelFetch.run$default(OnboardingModelFetch.INSTANCE, this.$targets, 0L, new OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$runBoundedFetch$1$result$1(this.$providerRepository, null), (Continuation) this, 2, null);
                    if (objRun$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objRun$default;
                    break;
                    break;
                case BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD /* 1 */:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                OnboardingModelFetch.Result result = (OnboardingModelFetch.Result) $result;
                Iterable $this$filterTo$iv$iv = ((ProviderConfig) this.$providerRepository.getConfig().getValue()).getInstances();
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filterTo$iv$iv) {
                    ProviderInstance it = (ProviderInstance) element$iv$iv;
                    if (it.isEnabled()) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                Iterable $this$map$iv = (List) destination$iv$iv;
                Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    ProviderInstance it2 = (ProviderInstance) item$iv$iv;
                    destination$iv$iv2.add(it2.getId());
                }
                Set ids = CollectionsKt.toSet((List) destination$iv$iv2);
                if (OnboardingModelSelectionScreenKt.OnboardingModelSelectionScreen$visibleEntryCount(this.$providerRepository, ids) == 0) {
                    this.$failureDetail$delegate.setValue(result.getTimedOut() ? this.$timeoutText : CollectionsKt.joinToString$default(CollectionsKt.distinct(result.getErrors()), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
                }
                OnboardingModelSelectionScreenKt.OnboardingModelSelectionScreen$lambda$12(this.$fetching$delegate, false);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                th = th;
                OnboardingModelSelectionScreenKt.OnboardingModelSelectionScreen$lambda$12(this.$fetching$delegate, false);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
