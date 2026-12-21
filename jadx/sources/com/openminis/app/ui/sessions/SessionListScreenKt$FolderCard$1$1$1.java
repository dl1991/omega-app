package com.openminis.app.ui.sessions;

import androidx.compose.foundation.gestures.PressGestureScope;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpOffset;
import com.openminis.app.sandbox.ContainerDns;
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
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SessionListScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes20.dex */
@Metadata(k = ContainerDns.RESOLVER_MAX_SERVERS, mv = {2, 1, 0}, xi = 48)
final class SessionListScreenKt$FolderCard$1$1$1 implements PointerInputEventHandler {
    final /* synthetic */ Density $density;
    final /* synthetic */ HapticFeedback $headerHaptics;
    final /* synthetic */ MutableInteractionSource $headerPressInteractions;
    final /* synthetic */ MutableState<Boolean> $menuAlignEnd$delegate;
    final /* synthetic */ MutableState<Boolean> $menuOpen$delegate;
    final /* synthetic */ Function0<Unit> $onToggle;
    final /* synthetic */ MutableState<DpOffset> $pressOffset$delegate;

    SessionListScreenKt$FolderCard$1$1$1(HapticFeedback hapticFeedback, Density density, MutableState<DpOffset> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, MutableInteractionSource mutableInteractionSource, Function0<Unit> function0) {
        this.$headerHaptics = hapticFeedback;
        this.$density = density;
        this.$pressOffset$delegate = mutableState;
        this.$menuAlignEnd$delegate = mutableState2;
        this.$menuOpen$delegate = mutableState3;
        this.$headerPressInteractions = mutableInteractionSource;
        this.$onToggle = function0;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sessions.SessionListScreenKt$FolderCard$1$1$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: SessionListScreen.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/PressGestureScope;", "offset", "Landroidx/compose/ui/geometry/Offset;"}, k = ContainerDns.RESOLVER_MAX_SERVERS, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListScreenKt$FolderCard$1$1$1$2", f = "SessionListScreen.kt", i = {0, 0, 1}, l = {2849, 2850, 2851}, m = "invokeSuspend", n = {"$this$detectTapGestures", "press", "press"}, s = {"L$0", "L$1", "L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> {
        final /* synthetic */ MutableInteractionSource $headerPressInteractions;
        /* synthetic */ long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(MutableInteractionSource mutableInteractionSource, Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
            this.$headerPressInteractions = mutableInteractionSource;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m226invoked4ec7I((PressGestureScope) obj, ((Offset) obj2).unbox-impl(), (Continuation) obj3);
        }

        /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
        public final Object m226invoked4ec7I(PressGestureScope pressGestureScope, long j, Continuation<? super Unit> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$headerPressInteractions, continuation);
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
        public final Object invokeSuspend(Object $result) {
            PressGestureScope $this$detectTapGestures;
            PressInteraction.Press press;
            Object objTryAwaitRelease;
            PressInteraction.Press press2;
            boolean released;
            MutableInteractionSource mutableInteractionSource;
            PressInteraction cancel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    $this$detectTapGestures = (PressGestureScope) this.L$0;
                    long offset = this.J$0;
                    press = new PressInteraction.Press(offset, (DefaultConstructorMarker) null);
                    this.L$0 = $this$detectTapGestures;
                    this.L$1 = press;
                    this.label = 1;
                    if (this.$headerPressInteractions.emit((Interaction) press, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.L$0 = press;
                    this.L$1 = null;
                    this.label = 2;
                    objTryAwaitRelease = $this$detectTapGestures.tryAwaitRelease((Continuation) this);
                    if (objTryAwaitRelease == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objTryAwaitRelease;
                    press2 = press;
                    released = ((Boolean) $result).booleanValue();
                    mutableInteractionSource = this.$headerPressInteractions;
                    if (released) {
                        cancel = new PressInteraction.Release(press2);
                    } else {
                        cancel = new PressInteraction.Cancel(press2);
                    }
                    this.L$0 = null;
                    this.label = 3;
                    if (mutableInteractionSource.emit((Interaction) cancel, (Continuation) this) == coroutine_suspended) {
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
                    objTryAwaitRelease = $this$detectTapGestures.tryAwaitRelease((Continuation) this);
                    if (objTryAwaitRelease == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objTryAwaitRelease;
                    press2 = press;
                    released = ((Boolean) $result).booleanValue();
                    mutableInteractionSource = this.$headerPressInteractions;
                    if (released) {
                        cancel = new PressInteraction.Release(press2);
                    } else {
                        cancel = new PressInteraction.Cancel(press2);
                    }
                    this.L$0 = null;
                    this.label = 3;
                    if (mutableInteractionSource.emit((Interaction) cancel, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    PressInteraction.Press press3 = (PressInteraction.Press) this.L$0;
                    ResultKt.throwOnFailure($result);
                    press2 = press3;
                    released = ((Boolean) $result).booleanValue();
                    mutableInteractionSource = this.$headerPressInteractions;
                    if (released) {
                        cancel = new PressInteraction.Release(press2);
                    } else {
                        cancel = new PressInteraction.Cancel(press2);
                    }
                    this.L$0 = null;
                    this.label = 3;
                    if (mutableInteractionSource.emit((Interaction) cancel, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case ContainerDns.RESOLVER_MAX_SERVERS /* 3 */:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object invoke(final PointerInputScope $this$pointerInput, Continuation<? super Unit> continuation) {
        final HapticFeedback hapticFeedback = this.$headerHaptics;
        final Density density = this.$density;
        final MutableState<DpOffset> mutableState = this.$pressOffset$delegate;
        final MutableState<Boolean> mutableState2 = this.$menuAlignEnd$delegate;
        final MutableState<Boolean> mutableState3 = this.$menuOpen$delegate;
        Function1 function1 = new Function1() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$FolderCard$1$1$1$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return SessionListScreenKt$FolderCard$1$1$1.invoke$lambda$1(hapticFeedback, density, $this$pointerInput, mutableState, mutableState2, mutableState3, (Offset) obj);
            }
        };
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$headerPressInteractions, null);
        final Function0<Unit> function0 = this.$onToggle;
        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$pointerInput, (Function1) null, function1, anonymousClass2, new Function1() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$FolderCard$1$1$1$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return SessionListScreenKt$FolderCard$1$1$1.invoke$lambda$2(function0, (Offset) obj);
            }
        }, continuation, 1, (Object) null);
        return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2(Function0 $onToggle, Offset it) {
        $onToggle.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1(HapticFeedback $headerHaptics, Density $density, PointerInputScope $this_pointerInput, MutableState $pressOffset$delegate, MutableState $menuAlignEnd$delegate, MutableState $menuOpen$delegate, Offset offset) {
        $headerHaptics.performHapticFeedback-CdsT49E(HapticFeedbackType.Companion.getLongPress-5zf0vsI());
        long arg0$iv = offset.unbox-impl();
        int bits$iv$iv$iv = (int) (arg0$iv >> 32);
        float x$iv = $density.toDp-u2uoSUM(Float.intBitsToFloat(bits$iv$iv$iv));
        long arg0$iv2 = offset.unbox-impl();
        int bits$iv$iv$iv2 = (int) (arg0$iv2 & 4294967295L);
        float y$iv = $density.toDp-u2uoSUM(Float.intBitsToFloat(bits$iv$iv$iv2));
        long v1$iv$iv = Float.floatToRawIntBits(x$iv);
        long v2$iv$iv = Float.floatToRawIntBits(y$iv);
        SessionListScreenKt.FolderCard$lambda$274($pressOffset$delegate, DpOffset.constructor-impl((v1$iv$iv << 32) | (4294967295L & v2$iv$iv)));
        long arg0$iv3 = offset.unbox-impl();
        int bits$iv$iv$iv3 = (int) (arg0$iv3 >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(bits$iv$iv$iv3);
        long arg0$iv4 = $this_pointerInput.getSize-YbymL2g();
        SessionListScreenKt.FolderCard$lambda$277($menuAlignEnd$delegate, fIntBitsToFloat > ((float) ((int) (arg0$iv4 >> 32))) / 2.0f);
        SessionListScreenKt.FolderCard$lambda$271($menuOpen$delegate, true);
        return Unit.INSTANCE;
    }
}
