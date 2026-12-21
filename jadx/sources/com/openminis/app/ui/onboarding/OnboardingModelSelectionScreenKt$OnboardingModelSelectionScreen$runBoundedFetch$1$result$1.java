package com.openminis.app.ui.onboarding;

import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.repository.ProviderRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: OnboardingModelSelectionScreen.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "inst", "Lcom/openminis/app/data/model/ProviderInstance;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.onboarding.OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$runBoundedFetch$1$result$1", f = "OnboardingModelSelectionScreen.kt", i = {0}, l = {120}, m = "invokeSuspend", n = {"vendorError"}, s = {"L$0"})
final class OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$runBoundedFetch$1$result$1 extends SuspendLambda implements Function2<ProviderInstance, Continuation<? super String>, Object> {
    final /* synthetic */ ProviderRepository $providerRepository;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$runBoundedFetch$1$result$1(ProviderRepository providerRepository, Continuation<? super OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$runBoundedFetch$1$result$1> continuation) {
        super(2, continuation);
        this.$providerRepository = providerRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$runBoundedFetch$1$result$1 onboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$runBoundedFetch$1$result$1 = new OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$runBoundedFetch$1$result$1(this.$providerRepository, continuation);
        onboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$runBoundedFetch$1$result$1.L$0 = obj;
        return onboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$runBoundedFetch$1$result$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProviderInstance providerInstance, Continuation<? super String> continuation) {
        return ((OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$runBoundedFetch$1$result$1) create(providerInstance, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Ref.ObjectRef vendorError;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ProviderInstance inst = (ProviderInstance) this.L$0;
                Ref.ObjectRef vendorError2 = new Ref.ObjectRef();
                this.L$0 = vendorError2;
                this.label = 1;
                if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$providerRepository, inst, vendorError2, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                vendorError = vendorError2;
                break;
                break;
            case 1:
                vendorError = (Ref.ObjectRef) this.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return vendorError.element;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.onboarding.OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$runBoundedFetch$1$result$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: OnboardingModelSelectionScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/data/repository/ProviderRepository$ModelRefreshOutcome;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.onboarding.OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$runBoundedFetch$1$result$1$1", f = "OnboardingModelSelectionScreen.kt", i = {}, l = {121}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ProviderRepository.ModelRefreshOutcome>, Object> {
        final /* synthetic */ ProviderInstance $inst;
        final /* synthetic */ ProviderRepository $providerRepository;
        final /* synthetic */ Ref.ObjectRef<String> $vendorError;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ProviderRepository providerRepository, ProviderInstance providerInstance, Ref.ObjectRef<String> objectRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$providerRepository = providerRepository;
            this.$inst = providerInstance;
            this.$vendorError = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$providerRepository, this.$inst, this.$vendorError, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ProviderRepository.ModelRefreshOutcome> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    ProviderRepository providerRepository = this.$providerRepository;
                    ProviderInstance providerInstance = this.$inst;
                    final Ref.ObjectRef<String> objectRef = this.$vendorError;
                    this.label = 1;
                    Object objRefreshModels$default = ProviderRepository.refreshModels$default(providerRepository, providerInstance, false, new Function1() { // from class: com.openminis.app.ui.onboarding.OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$runBoundedFetch$1$result$1$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$runBoundedFetch$1$result$1.AnonymousClass1.invokeSuspend$lambda$0(objectRef, (String) obj);
                        }
                    }, this, 2, null);
                    if (objRefreshModels$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objRefreshModels$default;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final Unit invokeSuspend$lambda$0(Ref.ObjectRef $vendorError, String str) {
            $vendorError.element = str;
            return Unit.INSTANCE;
        }
    }
}
