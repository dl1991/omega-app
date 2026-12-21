package com.openminis.app.ui.settings;

import androidx.compose.runtime.MutableState;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.repository.CodexDiscoveryAuthException;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.logging.AppLogger;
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

/* JADX INFO: compiled from: ProviderDetailScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$10$2$1$1", f = "ProviderDetailScreen.kt", i = {}, l = {665}, m = "invokeSuspend", n = {}, s = {})
final class ProviderDetailScreenKt$ProviderDetailScreen$9$10$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ProviderInstance $instance;
    final /* synthetic */ MutableState<Boolean> $isRefreshing$delegate;
    final /* synthetic */ ProviderRepository $providerRepository;
    final /* synthetic */ MutableState<Boolean> $refreshAuthError$delegate;
    final /* synthetic */ MutableState<ProviderRepository.ModelRefreshOutcome> $refreshOutcome$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProviderDetailScreenKt$ProviderDetailScreen$9$10$2$1$1(ProviderRepository providerRepository, ProviderInstance providerInstance, MutableState<ProviderRepository.ModelRefreshOutcome> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, Continuation<? super ProviderDetailScreenKt$ProviderDetailScreen$9$10$2$1$1> continuation) {
        super(2, continuation);
        this.$providerRepository = providerRepository;
        this.$instance = providerInstance;
        this.$refreshOutcome$delegate = mutableState;
        this.$refreshAuthError$delegate = mutableState2;
        this.$isRefreshing$delegate = mutableState3;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProviderDetailScreenKt$ProviderDetailScreen$9$10$2$1$1(this.$providerRepository, this.$instance, this.$refreshOutcome$delegate, this.$refreshAuthError$delegate, this.$isRefreshing$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v11, types: [com.openminis.app.logging.AppLogger] */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v9 */
    public final Object invokeSuspend(Object obj) throws Throwable {
        MutableState<ProviderRepository.ModelRefreshOutcome> mutableState;
        ?? r14;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure((Object) obj);
                        mutableState = this.$refreshOutcome$delegate;
                        this.L$0 = mutableState;
                        this.label = 1;
                        Object objRefreshModels$default = ProviderRepository.refreshModels$default(this.$providerRepository, this.$instance, true, (Function1) null, (Continuation) this, 4, (Object) null);
                        if (objRefreshModels$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        r14 = objRefreshModels$default;
                        break;
                    case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                        MutableState<ProviderRepository.ModelRefreshOutcome> mutableState2 = (MutableState) this.L$0;
                        ResultKt.throwOnFailure((Object) obj);
                        mutableState = mutableState2;
                        r14 = obj;
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    ProviderDetailScreenKt.ProviderDetailScreen$lambda$80(mutableState, (ProviderRepository.ModelRefreshOutcome) r14);
                    obj = AppLogger.INSTANCE;
                    obj.info("ProviderDetail", "Refreshed models for " + this.$instance.getId());
                    ProviderDetailScreenKt.ProviderDetailScreen$lambda$74(this.$isRefreshing$delegate, false);
                } catch (CodexDiscoveryAuthException e) {
                    e = e;
                    obj = obj;
                    AppLogger.INSTANCE.warning("ProviderDetail", "Refresh rejected credential: " + e.getMessage());
                    ProviderDetailScreenKt.ProviderDetailScreen$lambda$77(this.$refreshAuthError$delegate, true);
                    ProviderDetailScreenKt.ProviderDetailScreen$lambda$74(this.$isRefreshing$delegate, false);
                } catch (Throwable th) {
                    th = th;
                    ProviderDetailScreenKt.ProviderDetailScreen$lambda$74(this.$isRefreshing$delegate, false);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (CodexDiscoveryAuthException e2) {
            e = e2;
        }
        return Unit.INSTANCE;
    }
}
