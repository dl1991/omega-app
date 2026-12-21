package com.openminis.app.speech.correction;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: VoiceCorrectionEngine.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/openminis/app/speech/correction/CorrectionCandidate;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.speech.correction.VoiceCorrectionEngine$retrieveCandidates$fetched$1", f = "VoiceCorrectionEngine.kt", i = {0}, l = {161}, m = "invokeSuspend", n = {"destination$iv$iv"}, s = {"L$0"})
final class VoiceCorrectionEngine$retrieveCandidates$fetched$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends CorrectionCandidate>>, Object> {
    final /* synthetic */ String $locale;
    final /* synthetic */ List<String> $missing;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ VoiceCorrectionEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VoiceCorrectionEngine$retrieveCandidates$fetched$1(VoiceCorrectionEngine voiceCorrectionEngine, List<String> list, String str, Continuation<? super VoiceCorrectionEngine$retrieveCandidates$fetched$1> continuation) {
        super(2, continuation);
        this.this$0 = voiceCorrectionEngine;
        this.$missing = list;
        this.$locale = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VoiceCorrectionEngine$retrieveCandidates$fetched$1 voiceCorrectionEngine$retrieveCandidates$fetched$1 = new VoiceCorrectionEngine$retrieveCandidates$fetched$1(this.this$0, this.$missing, this.$locale, continuation);
        voiceCorrectionEngine$retrieveCandidates$fetched$1.L$0 = obj;
        return voiceCorrectionEngine$retrieveCandidates$fetched$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends CorrectionCandidate>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<CorrectionCandidate>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<CorrectionCandidate>> continuation) {
        return ((VoiceCorrectionEngine$retrieveCandidates$fetched$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:16:0x00b9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x00ba  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x00ba -> B:18:0x00c4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.speech.correction.VoiceCorrectionEngine$retrieveCandidates$fetched$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
