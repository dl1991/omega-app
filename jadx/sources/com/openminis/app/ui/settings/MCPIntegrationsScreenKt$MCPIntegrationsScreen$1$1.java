package com.openminis.app.ui.settings;

import com.openminis.app.data.repository.MCPRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MCPIntegrationsScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.MCPIntegrationsScreenKt$MCPIntegrationsScreen$1$1", f = "MCPIntegrationsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MCPIntegrationsScreenKt$MCPIntegrationsScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MCPRepository $mcpRepository;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MCPIntegrationsScreenKt$MCPIntegrationsScreen$1$1(MCPRepository mCPRepository, Continuation<? super MCPIntegrationsScreenKt$MCPIntegrationsScreen$1$1> continuation) {
        super(2, continuation);
        this.$mcpRepository = mCPRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MCPIntegrationsScreenKt$MCPIntegrationsScreen$1$1(this.$mcpRepository, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MCPIntegrationsScreenKt$MCPIntegrationsScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                this.$mcpRepository.reloadFromDisk();
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
