package com.openminis.app.ui.chat;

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

/* JADX INFO: compiled from: StreamingMarkdownText.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.StreamingMarkdownTextKt$RenderMdAudio$2$1", f = "StreamingMarkdownText.kt", i = {}, l = {3480}, m = "invokeSuspend", n = {}, s = {})
final class StreamingMarkdownTextKt$RenderMdAudio$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $isPlaying$delegate;
    final /* synthetic */ MediaPlayer $player;
    final /* synthetic */ MutableState<Integer> $positionMs$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StreamingMarkdownTextKt$RenderMdAudio$2$1(MediaPlayer mediaPlayer, MutableState<Boolean> mutableState, MutableState<Integer> mutableState2, Continuation<? super StreamingMarkdownTextKt$RenderMdAudio$2$1> continuation) {
        super(2, continuation);
        this.$player = mediaPlayer;
        this.$isPlaying$delegate = mutableState;
        this.$positionMs$delegate = mutableState2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StreamingMarkdownTextKt$RenderMdAudio$2$1(this.$player, this.$isPlaying$delegate, this.$positionMs$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        int currentPosition;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                break;
            case SendReturnMode.PREF_SEND /* 1 */:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (StreamingMarkdownTextKt.RenderMdAudio$lambda$216(this.$isPlaying$delegate) && this.$player != null) {
            MutableState<Integer> mutableState = this.$positionMs$delegate;
            try {
                currentPosition = this.$player.getCurrentPosition();
            } catch (Throwable th) {
                currentPosition = 0;
            }
            StreamingMarkdownTextKt.RenderMdAudio$lambda$220(mutableState, currentPosition);
            if (!this.$player.isPlaying()) {
                StreamingMarkdownTextKt.RenderMdAudio$lambda$217(this.$isPlaying$delegate, false);
                return Unit.INSTANCE;
            }
            this.label = 1;
            if (DelayKt.delay(200L, (Continuation) this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
