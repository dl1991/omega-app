package com.openminis.app.speech;

import com.mibot.core.eval.RunFacts;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;

/* JADX INFO: compiled from: ReadAloudPlayer.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ReadAloudPlayer$playBytes$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    final /* synthetic */ CancellableContinuation<Unit> $cont;
    final /* synthetic */ Ref.BooleanRef $resumed;
    final /* synthetic */ ReadAloudPlayer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ReadAloudPlayer$playBytes$2$1(Ref.BooleanRef booleanRef, ReadAloudPlayer readAloudPlayer, CancellableContinuation<? super Unit> cancellableContinuation) {
        super(0, Intrinsics.Kotlin.class, RunFacts.LEGACY_FINISH, "playBytes$lambda$18$finish(Lkotlin/jvm/internal/Ref$BooleanRef;Lcom/openminis/app/speech/ReadAloudPlayer;Lkotlinx/coroutines/CancellableContinuation;)V", 0);
        this.$resumed = booleanRef;
        this.this$0 = readAloudPlayer;
        this.$cont = cancellableContinuation;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ReadAloudPlayer.playBytes$lambda$18$finish(this.$resumed, this.this$0, this.$cont);
    }
}
