package com.openminis.app.ui.chat.share;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.ui.geometry.Offset;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatShareZoomViewer.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatShareZoomViewerKt$ChatShareZoomViewer$1$2$1$1$1", f = "ChatShareZoomViewer.kt", i = {}, l = {177, 178}, m = "invokeSuspend", n = {}, s = {})
final class ChatShareZoomViewerKt$ChatShareZoomViewer$1$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $centerShortContent;
    final /* synthetic */ float $contentW;
    final /* synthetic */ float $density;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $doubleTapZoom;
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ float $minZoom;
    final /* synthetic */ MutableFloatState $offsetX$delegate;
    final /* synthetic */ List<ChatShareViewerPage> $pages;
    final /* synthetic */ Offset $point;
    final /* synthetic */ float $target;
    final /* synthetic */ float $topClearanceDp;
    final /* synthetic */ List<Float> $tops;
    final /* synthetic */ float $totalH;
    final /* synthetic */ float $vpH;
    final /* synthetic */ float $vpW;
    final /* synthetic */ MutableFloatState $zoom$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatShareZoomViewerKt$ChatShareZoomViewer$1$2$1$1$1(Animatable<Float, AnimationVector1D> animatable, float f, MutableFloatState mutableFloatState, Offset offset, float f2, float f3, float f4, LazyListState lazyListState, List<ChatShareViewerPage> list, List<Float> list2, float f5, MutableFloatState mutableFloatState2, float f6, boolean z, float f7, float f8, Continuation<? super ChatShareZoomViewerKt$ChatShareZoomViewer$1$2$1$1$1> continuation) {
        super(2, continuation);
        this.$doubleTapZoom = animatable;
        this.$target = f;
        this.$zoom$delegate = mutableFloatState;
        this.$point = offset;
        this.$minZoom = f2;
        this.$density = f3;
        this.$contentW = f4;
        this.$listState = lazyListState;
        this.$pages = list;
        this.$tops = list2;
        this.$vpW = f5;
        this.$offsetX$delegate = mutableFloatState2;
        this.$totalH = f6;
        this.$centerShortContent = z;
        this.$vpH = f7;
        this.$topClearanceDp = f8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatShareZoomViewerKt$ChatShareZoomViewer$1$2$1$1$1(this.$doubleTapZoom, this.$target, this.$zoom$delegate, this.$point, this.$minZoom, this.$density, this.$contentW, this.$listState, this.$pages, this.$tops, this.$vpW, this.$offsetX$delegate, this.$totalH, this.$centerShortContent, this.$vpH, this.$topClearanceDp, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatShareZoomViewerKt$ChatShareZoomViewer$1$2$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x009d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x009e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object $result2;
        Animatable<Float, AnimationVector1D> animatable;
        Float fBoxFloat;
        TweenSpec tweenSpecTween$default;
        Function1 function1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                $result2 = $result;
                this.label = 1;
                if (this.$doubleTapZoom.snapTo(Boxing.boxFloat(ChatShareZoomViewerKt.AnonymousClass1.invoke$lambda$3(this.$zoom$delegate)), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                animatable = this.$doubleTapZoom;
                fBoxFloat = Boxing.boxFloat(this.$target);
                tweenSpecTween$default = AnimationSpecKt.tween$default(250, 0, null, 6, null);
                final Offset offset = this.$point;
                final float f = this.$minZoom;
                final float f2 = this.$density;
                final float f3 = this.$contentW;
                final LazyListState lazyListState = this.$listState;
                final List<ChatShareViewerPage> list = this.$pages;
                final List<Float> list2 = this.$tops;
                final MutableFloatState mutableFloatState = this.$zoom$delegate;
                final float f4 = this.$vpW;
                final MutableFloatState mutableFloatState2 = this.$offsetX$delegate;
                final float f5 = this.$totalH;
                final boolean z = this.$centerShortContent;
                final float f6 = this.$vpH;
                final float f7 = this.$topClearanceDp;
                function1 = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareZoomViewerKt$ChatShareZoomViewer$1$2$1$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatShareZoomViewerKt$ChatShareZoomViewer$1$2$1$1$1.invokeSuspend$lambda$0(offset, f, f2, f3, lazyListState, list, list2, mutableFloatState, f4, mutableFloatState2, f5, z, f6, f7, (Animatable) obj);
                    }
                };
                this.label = 2;
                if (animatable.animateTo(fBoxFloat, (4 & 2) != 0 ? animatable.defaultSpringSpec : tweenSpecTween$default, (4 & 4) != 0 ? animatable.getVelocity() : null, (4 & 8) != 0 ? null : function1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                $result2 = $result;
                ResultKt.throwOnFailure($result2);
                animatable = this.$doubleTapZoom;
                fBoxFloat = Boxing.boxFloat(this.$target);
                tweenSpecTween$default = AnimationSpecKt.tween$default(250, 0, null, 6, null);
                final Offset offset2 = this.$point;
                final float f8 = this.$minZoom;
                final float f9 = this.$density;
                final float f10 = this.$contentW;
                final LazyListState lazyListState2 = this.$listState;
                final List list3 = this.$pages;
                final List list4 = this.$tops;
                final MutableFloatState mutableFloatState3 = this.$zoom$delegate;
                final float f11 = this.$vpW;
                final MutableFloatState mutableFloatState4 = this.$offsetX$delegate;
                final float f12 = this.$totalH;
                final boolean z2 = this.$centerShortContent;
                final float f13 = this.$vpH;
                final float f14 = this.$topClearanceDp;
                function1 = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareZoomViewerKt$ChatShareZoomViewer$1$2$1$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatShareZoomViewerKt$ChatShareZoomViewer$1$2$1$1$1.invokeSuspend$lambda$0(offset2, f8, f9, f10, lazyListState2, list3, list4, mutableFloatState3, f11, mutableFloatState4, f12, z2, f13, f14, (Animatable) obj);
                    }
                };
                this.label = 2;
                if (animatable.animateTo(fBoxFloat, (4 & 2) != 0 ? animatable.defaultSpringSpec : tweenSpecTween$default, (4 & 4) != 0 ? animatable.getVelocity() : null, (4 & 8) != 0 ? null : function1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(Offset $point, float $minZoom, float $density, float $contentW, LazyListState $listState, List $pages, List $tops, MutableFloatState $zoom$delegate, float $vpW, MutableFloatState $offsetX$delegate, float $totalH, boolean $centerShortContent, float $vpH, float $topClearanceDp, Animatable $this$animateTo) {
        ChatShareZoomViewerKt.AnonymousClass1.invoke$zoomAround($minZoom, $density, $contentW, $listState, $pages, $tops, $zoom$delegate, $vpW, $offsetX$delegate, $totalH, $centerShortContent, $vpH, $topClearanceDp, ((Number) $this$animateTo.getValue()).floatValue(), $point.m4969unboximpl());
        return Unit.INSTANCE;
    }
}
