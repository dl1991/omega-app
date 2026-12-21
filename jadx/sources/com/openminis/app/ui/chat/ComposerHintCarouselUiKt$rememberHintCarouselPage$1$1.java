package com.openminis.app.ui.chat;

import androidx.compose.runtime.MutableIntState;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ComposerHintCarouselUi.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ComposerHintCarouselUiKt$rememberHintCarouselPage$1$1", f = "ComposerHintCarouselUi.kt", i = {}, l = {132}, m = "invokeSuspend", n = {}, s = {})
final class ComposerHintCarouselUiKt$rememberHintCarouselPage$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ComposerHintCarousel $carousel;
    final /* synthetic */ boolean $composerEmpty;
    final /* synthetic */ ContextUsageHint $hint;
    final /* synthetic */ LifecycleOwner $lifecycleOwner;
    final /* synthetic */ MutableIntState $page$delegate;
    final /* synthetic */ int $pageCount;
    final /* synthetic */ boolean $screenReaderOn;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ComposerHintCarouselUiKt$rememberHintCarouselPage$1$1(ComposerHintCarousel composerHintCarousel, int i, ContextUsageHint contextUsageHint, boolean z, boolean z2, LifecycleOwner lifecycleOwner, MutableIntState mutableIntState, Continuation<? super ComposerHintCarouselUiKt$rememberHintCarouselPage$1$1> continuation) {
        super(2, continuation);
        this.$carousel = composerHintCarousel;
        this.$pageCount = i;
        this.$hint = contextUsageHint;
        this.$composerEmpty = z;
        this.$screenReaderOn = z2;
        this.$lifecycleOwner = lifecycleOwner;
        this.$page$delegate = mutableIntState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComposerHintCarouselUiKt$rememberHintCarouselPage$1$1(this.$carousel, this.$pageCount, this.$hint, this.$composerEmpty, this.$screenReaderOn, this.$lifecycleOwner, this.$page$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ComposerHintCarouselUiKt$rememberHintCarouselPage$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!this.$carousel.canTurn(this.$pageCount, this.$hint != null, this.$composerEmpty, this.$screenReaderOn)) {
                    return Unit.INSTANCE;
                }
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(this.$lifecycleOwner, Lifecycle.State.RESUMED, new AnonymousClass1(this.$carousel, this.$pageCount, this.$composerEmpty, this.$screenReaderOn, this.$page$delegate, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ComposerHintCarouselUiKt$rememberHintCarouselPage$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ComposerHintCarouselUi.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.ComposerHintCarouselUiKt$rememberHintCarouselPage$1$1$1", f = "ComposerHintCarouselUi.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ComposerHintCarousel $carousel;
        final /* synthetic */ boolean $composerEmpty;
        final /* synthetic */ MutableIntState $page$delegate;
        final /* synthetic */ int $pageCount;
        final /* synthetic */ boolean $screenReaderOn;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ComposerHintCarousel composerHintCarousel, int i, boolean z, boolean z2, MutableIntState mutableIntState, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$carousel = composerHintCarousel;
            this.$pageCount = i;
            this.$composerEmpty = z;
            this.$screenReaderOn = z2;
            this.$page$delegate = mutableIntState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$carousel, this.$pageCount, this.$composerEmpty, this.$screenReaderOn, this.$page$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0029  */
        /* JADX WARN: Code duplicated, block: B:12:0x0036 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0034 -> B:13:0x0037). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                switch(r1) {
                    case 0: goto L16;
                    case 1: goto L11;
                    default: goto L9;
                }
            L9:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L11:
                kotlin.ResultKt.throwOnFailure(r8)
                r1 = r7
                goto L37
            L16:
                kotlin.ResultKt.throwOnFailure(r8)
                r1 = r7
            L1a:
                com.openminis.app.ui.chat.ComposerHintCarousel r2 = r1.$carousel
                int r3 = r1.$pageCount
                boolean r4 = r1.$composerEmpty
                boolean r5 = r1.$screenReaderOn
                r6 = 1
                boolean r2 = r2.canTurn(r3, r6, r4, r5)
                if (r2 == 0) goto L45
                r2 = r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                r1.label = r6
                r3 = 5000(0x1388, double:2.4703E-320)
                java.lang.Object r2 = kotlinx.coroutines.DelayKt.delay(r3, r2)
                if (r2 != r0) goto L37
                return r0
            L37:
                androidx.compose.runtime.MutableIntState r2 = r1.$page$delegate
                com.openminis.app.ui.chat.ComposerHintCarousel r3 = r1.$carousel
                int r4 = r1.$pageCount
                int r3 = r3.turn(r4)
                com.openminis.app.ui.chat.ComposerHintCarouselUiKt.access$rememberHintCarouselPage$lambda$18(r2, r3)
                goto L1a
            L45:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.ComposerHintCarouselUiKt$rememberHintCarouselPage$1$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
