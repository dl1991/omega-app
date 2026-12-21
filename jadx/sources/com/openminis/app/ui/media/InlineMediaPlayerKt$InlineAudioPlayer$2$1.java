package com.openminis.app.ui.media;

import android.media.MediaPlayer;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: InlineMediaPlayer.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.media.InlineMediaPlayerKt$InlineAudioPlayer$2$1", f = "InlineMediaPlayer.kt", i = {0}, l = {129}, m = "invokeSuspend", n = {"$this$LaunchedEffect"}, s = {"L$0"})
final class InlineMediaPlayerKt$InlineAudioPlayer$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $isPlaying$delegate;
    final /* synthetic */ MediaPlayer $mediaPlayer;
    final /* synthetic */ MutableState<String> $position$delegate;
    final /* synthetic */ MutableFloatState $progress$delegate;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InlineMediaPlayerKt$InlineAudioPlayer$2$1(MediaPlayer mediaPlayer, MutableState<Boolean> mutableState, MutableFloatState mutableFloatState, MutableState<String> mutableState2, Continuation<? super InlineMediaPlayerKt$InlineAudioPlayer$2$1> continuation) {
        super(2, continuation);
        this.$mediaPlayer = mediaPlayer;
        this.$isPlaying$delegate = mutableState;
        this.$progress$delegate = mutableFloatState;
        this.$position$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InlineMediaPlayerKt$InlineAudioPlayer$2$1 inlineMediaPlayerKt$InlineAudioPlayer$2$1 = new InlineMediaPlayerKt$InlineAudioPlayer$2$1(this.$mediaPlayer, this.$isPlaying$delegate, this.$progress$delegate, this.$position$delegate, continuation);
        inlineMediaPlayerKt$InlineAudioPlayer$2$1.L$0 = obj;
        return inlineMediaPlayerKt$InlineAudioPlayer$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InlineMediaPlayerKt$InlineAudioPlayer$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        CoroutineScope $this$LaunchedEffect;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                $this$LaunchedEffect = (CoroutineScope) this.L$0;
                break;
            case 1:
                $this$LaunchedEffect = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (InlineMediaPlayerKt.InlineAudioPlayer$lambda$1(this.$isPlaying$delegate) && CoroutineScopeKt.isActive($this$LaunchedEffect)) {
            try {
                int pos = this.$mediaPlayer.getCurrentPosition();
                int dur = RangesKt.coerceAtLeast(this.$mediaPlayer.getDuration(), 1);
                InlineMediaPlayerKt.InlineAudioPlayer$lambda$5(this.$progress$delegate, pos / dur);
                InlineMediaPlayerKt.InlineAudioPlayer$lambda$11(this.$position$delegate, InlineMediaPlayerKt.formatDuration(pos));
            } catch (Exception e) {
            }
            this.L$0 = $this$LaunchedEffect;
            this.label = 1;
            if (DelayKt.delay(250L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
