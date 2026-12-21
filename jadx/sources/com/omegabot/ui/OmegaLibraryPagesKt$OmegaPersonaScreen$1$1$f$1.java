package com.omegabot.ui;

import android.content.Context;
import com.openminis.app.agent.SoulFile;
import com.openminis.app.agent.SoulMDParser;
import com.openminis.app.agent.SoulStore;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OmegaLibraryPages.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/agent/SoulFile;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$1$1$f$1", f = "OmegaLibraryPages.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class OmegaLibraryPagesKt$OmegaPersonaScreen$1$1$f$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SoulFile>, Object> {
    final /* synthetic */ Context $ctx;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OmegaLibraryPagesKt$OmegaPersonaScreen$1$1$f$1(Context context, Continuation<? super OmegaLibraryPagesKt$OmegaPersonaScreen$1$1$f$1> continuation) {
        super(2, continuation);
        this.$ctx = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OmegaLibraryPagesKt$OmegaPersonaScreen$1$1$f$1(this.$ctx, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SoulFile> continuation) {
        return ((OmegaLibraryPagesKt$OmegaPersonaScreen$1$1$f$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                SoulStore.INSTANCE.ensureExists(this.$ctx);
                SoulFile soulFileLoad = SoulStore.INSTANCE.load(this.$ctx);
                return soulFileLoad == null ? SoulMDParser.INSTANCE.parse(SoulStore.INSTANCE.getDEFAULT_CONTENT()) : soulFileLoad;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
