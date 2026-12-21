package com.openminis.app.ui.media;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: InlineMediaPlayer.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.media.InlineMediaPlayerKt$FullscreenVideoContent$3$1", f = "InlineMediaPlayer.kt", i = {}, l = {412}, m = "invokeSuspend", n = {}, s = {})
final class InlineMediaPlayerKt$FullscreenVideoContent$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $isPlaying$delegate;
    final /* synthetic */ MutableState<Boolean> $scrubbing$delegate;
    final /* synthetic */ MutableState<Boolean> $showControls$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InlineMediaPlayerKt$FullscreenVideoContent$3$1(MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, Continuation<? super InlineMediaPlayerKt$FullscreenVideoContent$3$1> continuation) {
        super(2, continuation);
        this.$showControls$delegate = mutableState;
        this.$isPlaying$delegate = mutableState2;
        this.$scrubbing$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InlineMediaPlayerKt$FullscreenVideoContent$3$1(this.$showControls$delegate, this.$isPlaying$delegate, this.$scrubbing$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InlineMediaPlayerKt$FullscreenVideoContent$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (InlineMediaPlayerKt.FullscreenVideoContent$lambda$48(this.$showControls$delegate) && InlineMediaPlayerKt.FullscreenVideoContent$lambda$33(this.$isPlaying$delegate) && !InlineMediaPlayerKt.FullscreenVideoContent$lambda$42(this.$scrubbing$delegate)) {
                    this.label = 1;
                    if (DelayKt.delay(3000L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    InlineMediaPlayerKt.FullscreenVideoContent$lambda$49(this.$showControls$delegate, false);
                }
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                InlineMediaPlayerKt.FullscreenVideoContent$lambda$49(this.$showControls$delegate, false);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
