package com.mibot.core.cap.web.cdp;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: CdpInput.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.cap.web.cdp.InputTrack", f = "CdpInput.kt", i = {0, 0}, l = {121}, m = "drag$core", n = {"this", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY}, s = {"L$0", "L$1"})
final class InputTrack$drag$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InputTrack this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InputTrack$drag$1(InputTrack inputTrack, Continuation<? super InputTrack$drag$1> continuation) {
        super(continuation);
        this.this$0 = inputTrack;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.drag$core(null, 0.0d, 0.0d, null, this);
    }
}
