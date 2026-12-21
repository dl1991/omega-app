package com.openminis.app.speech.correction;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: CorrectionStrategy.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.speech.correction.LlmCorrectionStrategy$Companion", f = "CorrectionStrategy.kt", i = {0, 0, 0, 0, 0, 0}, l = {TarConstants.LF_OFFSET, 178}, m = "sendViaProvider", n = {"this", "context", "model", "request", "entry", "instance"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
final class LlmCorrectionStrategy$Companion$sendViaProvider$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LlmCorrectionStrategy.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LlmCorrectionStrategy$Companion$sendViaProvider$1(LlmCorrectionStrategy.Companion companion, Continuation<? super LlmCorrectionStrategy$Companion$sendViaProvider$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.sendViaProvider(null, null, null, null, this);
    }
}
