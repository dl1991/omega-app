package com.omegabot.core;

import android.content.Context;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.tools.ImageGenerateTool;
import com.openminis.app.tools.ToolExecutionResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* JADX INFO: compiled from: OmegaSelfCheck.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/tools/ToolExecutionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.core.OmegaSelfCheck$imageTest$2$r$1", f = "OmegaSelfCheck.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class OmegaSelfCheck$imageTest$2$r$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ToolExecutionResult>, Object> {
    final /* synthetic */ JSONObject $args;
    final /* synthetic */ Context $ctx;
    final /* synthetic */ ProviderRepository $repo;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OmegaSelfCheck$imageTest$2$r$1(Context context, ProviderRepository providerRepository, JSONObject jSONObject, Continuation<? super OmegaSelfCheck$imageTest$2$r$1> continuation) {
        super(2, continuation);
        this.$ctx = context;
        this.$repo = providerRepository;
        this.$args = jSONObject;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OmegaSelfCheck$imageTest$2$r$1(this.$ctx, this.$repo, this.$args, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ToolExecutionResult> continuation) {
        return ((OmegaSelfCheck$imageTest$2$r$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                ImageGenerateTool imageGenerateTool = ImageGenerateTool.INSTANCE;
                Context context = this.$ctx;
                ProviderRepository providerRepository = this.$repo;
                String string = this.$args.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return imageGenerateTool.execute(context, providerRepository, null, string);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
