package com.openminis.app.ui.sessions;

import androidx.compose.foundation.gestures.PressGestureScope;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.diagnostics.PerfLongCtx;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: SessionListScreen.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class SessionListScreenKt$SessionRow$1$1 implements PointerInputEventHandler {
    final /* synthetic */ Function0<Unit> $onClick;
    final /* synthetic */ Function1<Offset, Unit> $onLongClick;
    final /* synthetic */ MutableInteractionSource $pressInteractions;
    final /* synthetic */ HapticFeedback $rowHaptics;
    final /* synthetic */ ChatSessionEntity $session;

    /* JADX WARN: Multi-variable type inference failed */
    SessionListScreenKt$SessionRow$1$1(HapticFeedback hapticFeedback, Function1<? super Offset, Unit> function1, MutableInteractionSource mutableInteractionSource, ChatSessionEntity chatSessionEntity, Function0<Unit> function0) {
        this.$rowHaptics = hapticFeedback;
        this.$onLongClick = function1;
        this.$pressInteractions = mutableInteractionSource;
        this.$session = chatSessionEntity;
        this.$onClick = function0;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sessions.SessionListScreenKt$SessionRow$1$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: SessionListScreen.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/PressGestureScope;", "offset", "Landroidx/compose/ui/geometry/Offset;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListScreenKt$SessionRow$1$1$2", f = "SessionListScreen.kt", i = {0, 0, 1}, l = {3175, 3176, 3177}, m = "invokeSuspend", n = {"$this$detectTapGestures", "press", "press"}, s = {"L$0", "L$1", "L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> {
        final /* synthetic */ MutableInteractionSource $pressInteractions;
        /* synthetic */ long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(MutableInteractionSource mutableInteractionSource, Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
            this.$pressInteractions = mutableInteractionSource;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(PressGestureScope pressGestureScope, Offset offset, Continuation<? super Unit> continuation) {
            return m11804invoked4ec7I(pressGestureScope, offset.m4969unboximpl(), continuation);
        }

        /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
        public final Object m11804invoked4ec7I(PressGestureScope pressGestureScope, long j, Continuation<? super Unit> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$pressInteractions, continuation);
            anonymousClass2.L$0 = pressGestureScope;
            anonymousClass2.J$0 = j;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0062 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:15:0x0063  */
        /* JADX WARN: Code duplicated, block: B:18:0x0071  */
        /* JADX WARN: Code duplicated, block: B:19:0x0079  */
        /* JADX WARN: Code duplicated, block: B:22:0x0091 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:23:0x0092  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            PressGestureScope $this$detectTapGestures;
            PressInteraction.Press press;
            Object objTryAwaitRelease;
            PressInteraction.Press press2;
            boolean released;
            MutableInteractionSource mutableInteractionSource;
            PressInteraction.Cancel cancel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    $this$detectTapGestures = (PressGestureScope) this.L$0;
                    long offset = this.J$0;
                    press = new PressInteraction.Press(offset, null);
                    this.L$0 = $this$detectTapGestures;
                    this.L$1 = press;
                    this.label = 1;
                    if (this.$pressInteractions.emit(press, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.L$0 = press;
                    this.L$1 = null;
                    this.label = 2;
                    objTryAwaitRelease = $this$detectTapGestures.tryAwaitRelease(this);
                    if (objTryAwaitRelease == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objTryAwaitRelease;
                    press2 = press;
                    released = ((Boolean) $result).booleanValue();
                    mutableInteractionSource = this.$pressInteractions;
                    if (released) {
                        cancel = new PressInteraction.Release(press2);
                    } else {
                        cancel = new PressInteraction.Cancel(press2);
                    }
                    this.L$0 = null;
                    this.label = 3;
                    if (mutableInteractionSource.emit(cancel, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    press = (PressInteraction.Press) this.L$1;
                    $this$detectTapGestures = (PressGestureScope) this.L$0;
                    ResultKt.throwOnFailure($result);
                    this.L$0 = press;
                    this.L$1 = null;
                    this.label = 2;
                    objTryAwaitRelease = $this$detectTapGestures.tryAwaitRelease(this);
                    if (objTryAwaitRelease == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objTryAwaitRelease;
                    press2 = press;
                    released = ((Boolean) $result).booleanValue();
                    mutableInteractionSource = this.$pressInteractions;
                    if (released) {
                        cancel = new PressInteraction.Release(press2);
                    } else {
                        cancel = new PressInteraction.Cancel(press2);
                    }
                    this.L$0 = null;
                    this.label = 3;
                    if (mutableInteractionSource.emit(cancel, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    PressInteraction.Press press3 = (PressInteraction.Press) this.L$0;
                    ResultKt.throwOnFailure($result);
                    press2 = press3;
                    released = ((Boolean) $result).booleanValue();
                    mutableInteractionSource = this.$pressInteractions;
                    if (released) {
                        cancel = new PressInteraction.Release(press2);
                    } else {
                        cancel = new PressInteraction.Cancel(press2);
                    }
                    this.L$0 = null;
                    this.label = 3;
                    if (mutableInteractionSource.emit(cancel, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 3:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> continuation) {
        final HapticFeedback hapticFeedback = this.$rowHaptics;
        final Function1<Offset, Unit> function1 = this.$onLongClick;
        Function1 function2 = new Function1() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionRow$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SessionListScreenKt$SessionRow$1$1.invoke$lambda$0(hapticFeedback, function1, (Offset) obj);
            }
        };
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$pressInteractions, null);
        final ChatSessionEntity chatSessionEntity = this.$session;
        final Function0<Unit> function0 = this.$onClick;
        Object objDetectTapGestures = TapGestureDetectorKt.detectTapGestures($this$pointerInput, (13 & 1) != 0 ? null : null, (13 & 2) != 0 ? null : function2, (13 & 4) != 0 ? TapGestureDetectorKt.NoPressGesture : anonymousClass2, (13 & 8) != 0 ? null : new Function1() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionRow$1$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SessionListScreenKt$SessionRow$1$1.invoke$lambda$1(chatSessionEntity, function0, (Offset) obj);
            }
        }, continuation);
        return objDetectTapGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1(ChatSessionEntity $session, Function0 $onClick, Offset it) {
        PerfLongCtx.INSTANCE.click($session.getId());
        $onClick.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(HapticFeedback $rowHaptics, Function1 $onLongClick, Offset offset) {
        $rowHaptics.mo5977performHapticFeedbackCdsT49E(HapticFeedbackType.INSTANCE.m5990getLongPress5zf0vsI());
        $onLongClick.invoke(offset);
        return Unit.INSTANCE;
    }
}
