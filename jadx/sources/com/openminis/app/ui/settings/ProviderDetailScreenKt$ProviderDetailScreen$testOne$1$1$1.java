package com.openminis.app.ui.settings;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.mibot.providers.ModelTester;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ProviderDetailScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$testOne$1$1$1", f = "ProviderDetailScreen.kt", i = {}, l = {198}, m = "invokeSuspend", n = {}, s = {})
final class ProviderDetailScreenKt$ProviderDetailScreen$testOne$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $detailContext;
    final /* synthetic */ ProviderInstance $instance;
    final /* synthetic */ String $modelId;
    final /* synthetic */ ProviderRepository $providerRepository;
    final /* synthetic */ MutableState<Set<String>> $testingIds$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProviderDetailScreenKt$ProviderDetailScreen$testOne$1$1$1(Context context, ProviderRepository providerRepository, ProviderInstance providerInstance, String str, MutableState<Set<String>> mutableState, Continuation<? super ProviderDetailScreenKt$ProviderDetailScreen$testOne$1$1$1> continuation) {
        super(2, continuation);
        this.$detailContext = context;
        this.$providerRepository = providerRepository;
        this.$instance = providerInstance;
        this.$modelId = str;
        this.$testingIds$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProviderDetailScreenKt$ProviderDetailScreen$testOne$1$1$1(this.$detailContext, this.$providerRepository, this.$instance, this.$modelId, this.$testingIds$delegate, continuation);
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
                    Object objTest = ModelTester.INSTANCE.test(this.$detailContext, this.$providerRepository, this.$instance, this.$modelId, (Continuation) this);
                    if (objTest == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objTest;
                    break;
                case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                this.$testingIds$delegate.setValue(SetsKt.minus(ProviderDetailScreenKt.ProviderDetailScreen$lambda$57(this.$testingIds$delegate), this.$modelId));
                return Unit.INSTANCE;
            } catch (Throwable th) {
                th = th;
                this.$testingIds$delegate.setValue(SetsKt.minus(ProviderDetailScreenKt.ProviderDetailScreen$lambda$57(this.$testingIds$delegate), this.$modelId));
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
