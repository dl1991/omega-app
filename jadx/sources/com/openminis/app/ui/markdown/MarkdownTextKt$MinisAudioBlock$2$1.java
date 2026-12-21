package com.openminis.app.ui.markdown;

import android.media.MediaPlayer;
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

/* JADX INFO: compiled from: MarkdownText.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.markdown.MarkdownTextKt$MinisAudioBlock$2$1", f = "MarkdownText.kt", i = {}, l = {953}, m = "invokeSuspend", n = {}, s = {})
final class MarkdownTextKt$MinisAudioBlock$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $isPlaying$delegate;
    final /* synthetic */ MediaPlayer $player;
    final /* synthetic */ MutableState<Integer> $positionMs$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MarkdownTextKt$MinisAudioBlock$2$1(MediaPlayer mediaPlayer, MutableState<Boolean> mutableState, MutableState<Integer> mutableState2, Continuation<? super MarkdownTextKt$MinisAudioBlock$2$1> continuation) {
        super(2, continuation);
        this.$player = mediaPlayer;
        this.$isPlaying$delegate = mutableState;
        this.$positionMs$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MarkdownTextKt$MinisAudioBlock$2$1(this.$player, this.$isPlaying$delegate, this.$positionMs$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MarkdownTextKt$MinisAudioBlock$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        int currentPosition;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (MarkdownTextKt.MinisAudioBlock$lambda$88(this.$isPlaying$delegate) && this.$player != null) {
            MutableState<Integer> mutableState = this.$positionMs$delegate;
            try {
                currentPosition = this.$player.getCurrentPosition();
            } catch (Throwable th) {
                currentPosition = 0;
            }
            MarkdownTextKt.MinisAudioBlock$lambda$92(mutableState, currentPosition);
            if (!this.$player.isPlaying()) {
                MarkdownTextKt.MinisAudioBlock$lambda$89(this.$isPlaying$delegate, false);
                return Unit.INSTANCE;
            }
            this.label = 1;
            if (DelayKt.delay(200L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
