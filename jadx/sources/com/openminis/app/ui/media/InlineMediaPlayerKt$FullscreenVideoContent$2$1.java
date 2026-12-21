package com.openminis.app.ui.media;

import android.widget.VideoView;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: InlineMediaPlayer.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.media.InlineMediaPlayerKt$FullscreenVideoContent$2$1", f = "InlineMediaPlayer.kt", i = {0}, l = {405}, m = "invokeSuspend", n = {"$this$LaunchedEffect"}, s = {"L$0"})
final class InlineMediaPlayerKt$FullscreenVideoContent$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Integer> $durationMs$delegate;
    final /* synthetic */ MutableState<Boolean> $isPlaying$delegate;
    final /* synthetic */ MutableState<Integer> $positionMs$delegate;
    final /* synthetic */ MutableState<Boolean> $scrubbing$delegate;
    final /* synthetic */ MutableState<VideoView> $videoView$delegate;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InlineMediaPlayerKt$FullscreenVideoContent$2$1(MutableState<VideoView> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, MutableState<Integer> mutableState4, MutableState<Integer> mutableState5, Continuation<? super InlineMediaPlayerKt$FullscreenVideoContent$2$1> continuation) {
        super(2, continuation);
        this.$videoView$delegate = mutableState;
        this.$isPlaying$delegate = mutableState2;
        this.$scrubbing$delegate = mutableState3;
        this.$positionMs$delegate = mutableState4;
        this.$durationMs$delegate = mutableState5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InlineMediaPlayerKt$FullscreenVideoContent$2$1 inlineMediaPlayerKt$FullscreenVideoContent$2$1 = new InlineMediaPlayerKt$FullscreenVideoContent$2$1(this.$videoView$delegate, this.$isPlaying$delegate, this.$scrubbing$delegate, this.$positionMs$delegate, this.$durationMs$delegate, continuation);
        inlineMediaPlayerKt$FullscreenVideoContent$2$1.L$0 = obj;
        return inlineMediaPlayerKt$FullscreenVideoContent$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InlineMediaPlayerKt$FullscreenVideoContent$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
        while (CoroutineScopeKt.isActive($this$LaunchedEffect) && InlineMediaPlayerKt.FullscreenVideoContent$lambda$30(this.$videoView$delegate) != null) {
            if (InlineMediaPlayerKt.FullscreenVideoContent$lambda$33(this.$isPlaying$delegate) && !InlineMediaPlayerKt.FullscreenVideoContent$lambda$42(this.$scrubbing$delegate)) {
                try {
                    VideoView v = InlineMediaPlayerKt.FullscreenVideoContent$lambda$30(this.$videoView$delegate);
                    Intrinsics.checkNotNull(v);
                    InlineMediaPlayerKt.FullscreenVideoContent$lambda$40(this.$positionMs$delegate, v.getCurrentPosition());
                    if (InlineMediaPlayerKt.FullscreenVideoContent$lambda$36(this.$durationMs$delegate) <= 0) {
                        InlineMediaPlayerKt.FullscreenVideoContent$lambda$37(this.$durationMs$delegate, RangesKt.coerceAtLeast(v.getDuration(), 0));
                    }
                } catch (Throwable th) {
                }
            }
            this.L$0 = $this$LaunchedEffect;
            this.label = 1;
            if (DelayKt.delay(200L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
