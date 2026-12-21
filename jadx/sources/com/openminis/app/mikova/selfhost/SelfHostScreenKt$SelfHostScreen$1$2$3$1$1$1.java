package com.openminis.app.mikova.selfhost;

import androidx.compose.runtime.MutableState;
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
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: SelfHostScreen.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mikova.selfhost.SelfHostScreenKt$SelfHostScreen$1$2$3$1$1$1", f = "SelfHostScreen.kt", i = {}, l = {TarConstants.CHKSUM_OFFSET}, m = "invokeSuspend", n = {}, s = {})
final class SelfHostScreenKt$SelfHostScreen$1$2$3$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $apiKey$delegate;
    final /* synthetic */ SelfHostConfig $cfg;
    final /* synthetic */ MutableState<SelfHostTestResult> $result$delegate;
    final /* synthetic */ MutableState<String> $serverUrl$delegate;
    final /* synthetic */ MutableState<Boolean> $testing$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SelfHostScreenKt$SelfHostScreen$1$2$3$1$1$1(SelfHostConfig selfHostConfig, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<SelfHostTestResult> mutableState3, MutableState<Boolean> mutableState4, Continuation<? super SelfHostScreenKt$SelfHostScreen$1$2$3$1$1$1> continuation) {
        super(2, continuation);
        this.$cfg = selfHostConfig;
        this.$serverUrl$delegate = mutableState;
        this.$apiKey$delegate = mutableState2;
        this.$result$delegate = mutableState3;
        this.$testing$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SelfHostScreenKt$SelfHostScreen$1$2$3$1$1$1(this.$cfg, this.$serverUrl$delegate, this.$apiKey$delegate, this.$result$delegate, this.$testing$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SelfHostScreenKt$SelfHostScreen$1$2$3$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        MutableState<SelfHostTestResult> mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.$cfg.setServerUrl(SelfHostScreenKt.SelfHostScreen$lambda$3(this.$serverUrl$delegate));
                if (!StringsKt.isBlank(SelfHostScreenKt.SelfHostScreen$lambda$6(this.$apiKey$delegate))) {
                    this.$cfg.setApiKey(SelfHostScreenKt.SelfHostScreen$lambda$6(this.$apiKey$delegate));
                }
                mutableState = this.$result$delegate;
                this.L$0 = mutableState;
                this.label = 1;
                Object objTestConnection = this.$cfg.testConnection(this);
                if (objTestConnection == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objTestConnection;
                break;
            case 1:
                MutableState<SelfHostTestResult> mutableState2 = (MutableState) this.L$0;
                ResultKt.throwOnFailure($result);
                mutableState = mutableState2;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        SelfHostScreenKt.SelfHostScreen$lambda$10(mutableState, (SelfHostTestResult) $result);
        SelfHostScreenKt.SelfHostScreen$lambda$13(this.$testing$delegate, false);
        return Unit.INSTANCE;
    }
}
