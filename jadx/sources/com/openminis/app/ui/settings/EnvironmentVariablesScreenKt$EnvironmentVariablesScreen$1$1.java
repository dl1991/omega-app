package com.openminis.app.ui.settings;

import androidx.compose.runtime.MutableState;
import com.openminis.app.data.repository.EnvVarRepository;
import com.openminis.app.deeplink.DeepLinkCoordinator;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: EnvironmentVariablesScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.EnvironmentVariablesScreenKt$EnvironmentVariablesScreen$1$1", f = "EnvironmentVariablesScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class EnvironmentVariablesScreenKt$EnvironmentVariablesScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $editEntryId$delegate;
    final /* synthetic */ EnvVarRepository $envVarRepository;
    final /* synthetic */ MutableState<Boolean> $highlightEnabled$delegate;
    final /* synthetic */ MutableState<DeepLinkCoordinator.EnvVarCreate> $prefill$delegate;
    final /* synthetic */ MutableState<Boolean> $showAddSheet$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EnvironmentVariablesScreenKt$EnvironmentVariablesScreen$1$1(EnvVarRepository envVarRepository, MutableState<DeepLinkCoordinator.EnvVarCreate> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, Continuation<? super EnvironmentVariablesScreenKt$EnvironmentVariablesScreen$1$1> continuation) {
        super(2, continuation);
        this.$envVarRepository = envVarRepository;
        this.$prefill$delegate = mutableState;
        this.$editEntryId$delegate = mutableState2;
        this.$highlightEnabled$delegate = mutableState3;
        this.$showAddSheet$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EnvironmentVariablesScreenKt$EnvironmentVariablesScreen$1$1(this.$envVarRepository, this.$prefill$delegate, this.$editEntryId$delegate, this.$highlightEnabled$delegate, this.$showAddSheet$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((EnvironmentVariablesScreenKt$EnvironmentVariablesScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0066  */
    /* JADX WARN: Code duplicated, block: B:20:0x0074  */
    /* JADX WARN: Code duplicated, block: B:22:0x0079  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object element$iv;
        EnvVarRepository.EnvVarEntry existing;
        EnvVarRepository.EnvVarEntry it;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                DeepLinkCoordinator.EnvVarCreate link = DeepLinkCoordinator.INSTANCE.consumePendingEnvVarCreate();
                if (link != null) {
                    EnvVarRepository envVarRepository = this.$envVarRepository;
                    MutableState<DeepLinkCoordinator.EnvVarCreate> mutableState = this.$prefill$delegate;
                    MutableState<String> mutableState2 = this.$editEntryId$delegate;
                    MutableState<Boolean> mutableState3 = this.$highlightEnabled$delegate;
                    MutableState<Boolean> mutableState4 = this.$showAddSheet$delegate;
                    mutableState.setValue(link);
                    Iterable $this$firstOrNull$iv = envVarRepository.getEntries().getValue();
                    Iterator it2 = $this$firstOrNull$iv.iterator();
                    do {
                        if (it2.hasNext()) {
                            element$iv = it2.next();
                            it = (EnvVarRepository.EnvVarEntry) element$iv;
                        } else {
                            element$iv = null;
                        }
                        existing = (EnvVarRepository.EnvVarEntry) element$iv;
                        if (existing != null) {
                            EnvironmentVariablesScreenKt.EnvironmentVariablesScreen$lambda$6(mutableState2, existing.getId());
                            EnvironmentVariablesScreenKt.EnvironmentVariablesScreen$lambda$15(mutableState3, existing.getEnabled() ? false : true);
                        } else {
                            EnvironmentVariablesScreenKt.EnvironmentVariablesScreen$lambda$3(mutableState4, true);
                        }
                    } while (!StringsKt.equals(it.getKey(), StringsKt.trim((CharSequence) link.getKey()).toString(), true));
                    existing = (EnvVarRepository.EnvVarEntry) element$iv;
                    if (existing != null) {
                        EnvironmentVariablesScreenKt.EnvironmentVariablesScreen$lambda$6(mutableState2, existing.getId());
                        EnvironmentVariablesScreenKt.EnvironmentVariablesScreen$lambda$15(mutableState3, existing.getEnabled() ? false : true);
                    } else {
                        EnvironmentVariablesScreenKt.EnvironmentVariablesScreen$lambda$3(mutableState4, true);
                    }
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
