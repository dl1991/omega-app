package com.openminis.app.speech.correction;

import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: VoiceCorrectionEngine.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/openminis/app/speech/correction/CorrectionCandidate;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.speech.correction.VoiceCorrectionEngine$retrieveCandidates$fetched$1$1$1", f = "VoiceCorrectionEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class VoiceCorrectionEngine$retrieveCandidates$fetched$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends CorrectionCandidate>>, Object> {
    final /* synthetic */ String $locale;
    final /* synthetic */ List<String> $missing;
    final /* synthetic */ CorrectionSignalSource $source;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VoiceCorrectionEngine$retrieveCandidates$fetched$1$1$1(CorrectionSignalSource correctionSignalSource, List<String> list, String str, Continuation<? super VoiceCorrectionEngine$retrieveCandidates$fetched$1$1$1> continuation) {
        super(2, continuation);
        this.$source = correctionSignalSource;
        this.$missing = list;
        this.$locale = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VoiceCorrectionEngine$retrieveCandidates$fetched$1$1$1 voiceCorrectionEngine$retrieveCandidates$fetched$1$1$1 = new VoiceCorrectionEngine$retrieveCandidates$fetched$1$1$1(this.$source, this.$missing, this.$locale, continuation);
        voiceCorrectionEngine$retrieveCandidates$fetched$1$1$1.L$0 = obj;
        return voiceCorrectionEngine$retrieveCandidates$fetched$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends CorrectionCandidate>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<CorrectionCandidate>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<CorrectionCandidate>> continuation) {
        return ((VoiceCorrectionEngine$retrieveCandidates$fetched$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM13175constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                CorrectionSignalSource correctionSignalSource = this.$source;
                List<String> list = this.$missing;
                String str = this.$locale;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(correctionSignalSource.lookupCandidates(list, str, 20));
                    break;
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                return Result.m13178exceptionOrNullimpl(objM13175constructorimpl) == null ? objM13175constructorimpl : CollectionsKt.emptyList();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
