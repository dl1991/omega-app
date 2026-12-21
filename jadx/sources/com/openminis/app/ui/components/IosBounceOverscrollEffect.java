package com.openminis.app.ui.components;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Velocity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: IosBounceOverscrollEffect.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J3\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J<\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\"\u0010\u001b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001cH\u0096@¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010!\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0005H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\rR\u0014\u0010#\u001a\u00020$X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/openminis/app/ui/components/IosBounceOverscrollEffect;", "Landroidx/compose/foundation/OverscrollEffect;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "maxOverscrollPx", "", "<init>", "(Lkotlinx/coroutines/CoroutineScope;F)V", "offset", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/animation/core/AnimationVector1D;", "isInProgress", "", "()Z", "applyToScroll", "Landroidx/compose/ui/geometry/Offset;", "delta", "source", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "performScroll", "Lkotlin/Function1;", "applyToScroll-Rhakbz0", "(JILkotlin/jvm/functions/Function1;)J", "applyToFling", "", "velocity", "Landroidx/compose/ui/unit/Velocity;", "performFling", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "applyToFling-BMRW4eQ", "(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rubberBand", "currentOffset", "effectModifier", "Landroidx/compose/ui/Modifier;", "getEffectModifier", "()Landroidx/compose/ui/Modifier;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IosBounceOverscrollEffect implements OverscrollEffect {
    public static final int $stable = 0;
    private final Modifier effectModifier;
    private final float maxOverscrollPx;
    private final Animatable<Float, AnimationVector1D> offset;
    private final CoroutineScope scope;

    public IosBounceOverscrollEffect(CoroutineScope scope, float maxOverscrollPx) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.scope = scope;
        this.maxOverscrollPx = maxOverscrollPx;
        this.offset = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, null);
        this.effectModifier = LayoutModifierKt.layout(Modifier.INSTANCE, new Function3() { // from class: com.openminis.app.ui.components.IosBounceOverscrollEffect$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return IosBounceOverscrollEffect.effectModifier$lambda$1(this.f$0, (MeasureScope) obj, (Measurable) obj2, (Constraints) obj3);
            }
        });
    }

    public /* synthetic */ IosBounceOverscrollEffect(CoroutineScope coroutineScope, float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, (i & 2) != 0 ? 600.0f : f);
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public boolean isInProgress() {
        return !(this.offset.getValue().floatValue() == 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0045  */
    @Override // androidx.compose.foundation.OverscrollEffect
    /* JADX INFO: renamed from: applyToScroll-Rhakbz0 */
    public long mo239applyToScrollRhakbz0(long delta, int source, Function1<? super Offset, Offset> performScroll) {
        boolean sameSign;
        long preConsumed;
        Intrinsics.checkNotNullParameter(performScroll, "performScroll");
        float curOffset = this.offset.getValue().floatValue();
        if (curOffset == 0.0f) {
            sameSign = false;
        } else {
            int bits$iv$iv$iv = (int) (delta & 4294967295L);
            if (Math.signum(Float.intBitsToFloat(bits$iv$iv$iv)) == Math.signum(curOffset)) {
                sameSign = false;
            } else {
                sameSign = true;
            }
        }
        if (sameSign) {
            int bits$iv$iv$iv2 = (int) (delta & 4294967295L);
            int bits$iv$iv$iv3 = (int) (delta & 4294967295L);
            float correction = RangesKt.coerceAtMost(-curOffset, Math.abs(Float.intBitsToFloat(bits$iv$iv$iv2))) * Math.signum(Float.intBitsToFloat(bits$iv$iv$iv3));
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new IosBounceOverscrollEffect$applyToScroll$preConsumed$1(this, curOffset, correction, null), 3, null);
            long v1$iv$iv = Float.floatToRawIntBits(0.0f);
            long v2$iv$iv = Float.floatToRawIntBits(correction);
            preConsumed = Offset.m4951constructorimpl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
        } else {
            preConsumed = Offset.INSTANCE.m4975getZeroF1C5BW0();
        }
        long afterPre = Offset.m4963minusMKHz9U(delta, preConsumed);
        long consumedByInner = performScroll.invoke(Offset.m4948boximpl(afterPre)).m4969unboximpl();
        long leftover = Offset.m4963minusMKHz9U(afterPre, consumedByInner);
        int bits$iv$iv$iv4 = (int) (leftover & 4294967295L);
        if (!(Float.intBitsToFloat(bits$iv$iv$iv4) == 0.0f)) {
            long value$iv$iv = preConsumed;
            int bits$iv$iv$iv5 = (int) (value$iv$iv & 4294967295L);
            int bits$iv$iv$iv6 = (int) (leftover & 4294967295L);
            long value$iv$iv2 = preConsumed;
            int bits$iv$iv$iv7 = (int) (4294967295L & value$iv$iv2);
            float newOffset = Float.intBitsToFloat(bits$iv$iv$iv5) + curOffset + rubberBand(Float.intBitsToFloat(bits$iv$iv$iv6), Float.intBitsToFloat(bits$iv$iv$iv7) + curOffset);
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new IosBounceOverscrollEffect$applyToScroll$1(this, newOffset, null), 3, null);
        }
        return Offset.m4964plusMKHz9U(preConsumed, consumedByInner);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0081 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // androidx.compose.foundation.OverscrollEffect
    /* JADX INFO: renamed from: applyToFling-BMRW4eQ */
    public Object mo238applyToFlingBMRW4eQ(long velocity, Function2<? super Velocity, ? super Continuation<? super Velocity>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        IosBounceOverscrollEffect$applyToFling$1 iosBounceOverscrollEffect$applyToFling$1;
        IosBounceOverscrollEffect iosBounceOverscrollEffect;
        Object objInvoke;
        Animatable<Float, AnimationVector1D> animatable;
        Float fBoxFloat;
        SpringSpec springSpecSpring$default;
        Float fBoxFloat2;
        if (continuation instanceof IosBounceOverscrollEffect$applyToFling$1) {
            iosBounceOverscrollEffect$applyToFling$1 = (IosBounceOverscrollEffect$applyToFling$1) continuation;
            if ((iosBounceOverscrollEffect$applyToFling$1.label & Integer.MIN_VALUE) != 0) {
                iosBounceOverscrollEffect$applyToFling$1.label -= Integer.MIN_VALUE;
            } else {
                iosBounceOverscrollEffect$applyToFling$1 = new IosBounceOverscrollEffect$applyToFling$1(this, continuation);
            }
        } else {
            iosBounceOverscrollEffect$applyToFling$1 = new IosBounceOverscrollEffect$applyToFling$1(this, continuation);
        }
        Object $result = iosBounceOverscrollEffect$applyToFling$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (iosBounceOverscrollEffect$applyToFling$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                iosBounceOverscrollEffect = this;
                Velocity velocityM8175boximpl = Velocity.m8175boximpl(velocity);
                iosBounceOverscrollEffect$applyToFling$1.L$0 = iosBounceOverscrollEffect;
                iosBounceOverscrollEffect$applyToFling$1.label = 1;
                objInvoke = function2.invoke(velocityM8175boximpl, iosBounceOverscrollEffect$applyToFling$1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                long leftover = ((Velocity) objInvoke).getPackedValue();
                animatable = iosBounceOverscrollEffect.offset;
                fBoxFloat = Boxing.boxFloat(0.0f);
                springSpecSpring$default = AnimationSpecKt.spring$default(0.5f, 200.0f, null, 4, null);
                fBoxFloat2 = Boxing.boxFloat(Velocity.m8185getYimpl(leftover));
                iosBounceOverscrollEffect$applyToFling$1.L$0 = null;
                iosBounceOverscrollEffect$applyToFling$1.label = 2;
                if (animatable.animateTo(fBoxFloat, (4 & 2) != 0 ? animatable.defaultSpringSpec : springSpecSpring$default, (4 & 4) != 0 ? animatable.getVelocity() : fBoxFloat2, (4 & 8) != 0 ? null : null, iosBounceOverscrollEffect$applyToFling$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                IosBounceOverscrollEffect iosBounceOverscrollEffect2 = (IosBounceOverscrollEffect) iosBounceOverscrollEffect$applyToFling$1.L$0;
                ResultKt.throwOnFailure($result);
                iosBounceOverscrollEffect = iosBounceOverscrollEffect2;
                objInvoke = $result;
                long leftover2 = ((Velocity) objInvoke).getPackedValue();
                animatable = iosBounceOverscrollEffect.offset;
                fBoxFloat = Boxing.boxFloat(0.0f);
                springSpecSpring$default = AnimationSpecKt.spring$default(0.5f, 200.0f, null, 4, null);
                fBoxFloat2 = Boxing.boxFloat(Velocity.m8185getYimpl(leftover2));
                iosBounceOverscrollEffect$applyToFling$1.L$0 = null;
                iosBounceOverscrollEffect$applyToFling$1.label = 2;
                if (animatable.animateTo(fBoxFloat, (4 & 2) != 0 ? animatable.defaultSpringSpec : springSpecSpring$default, (4 & 4) != 0 ? animatable.getVelocity() : fBoxFloat2, (4 & 8) != 0 ? null : null, iosBounceOverscrollEffect$applyToFling$1) == coroutine_suspended) {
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

    private final float rubberBand(float delta, float currentOffset) {
        float pull = RangesKt.coerceAtMost(Math.abs(currentOffset), this.maxOverscrollPx);
        float resistance = (float) Math.pow(RangesKt.coerceAtLeast(1.0f - (pull / this.maxOverscrollPx), 0.0f), 0.55f);
        return delta * resistance;
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public Modifier getEffectModifier() {
        return this.effectModifier;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeasureResult effectModifier$lambda$1(final IosBounceOverscrollEffect this$0, MeasureScope layout, Measurable measurable, Constraints constraints) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        final Placeable placeable = measurable.mo6621measureBRTryo0(constraints.getValue());
        return MeasureScope.layout$default(layout, placeable.getWidth(), placeable.getHeight(), null, new Function1() { // from class: com.openminis.app.ui.components.IosBounceOverscrollEffect$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IosBounceOverscrollEffect.effectModifier$lambda$1$lambda$0(placeable, this$0, (Placeable.PlacementScope) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit effectModifier$lambda$1$lambda$0(Placeable $placeable, IosBounceOverscrollEffect this$0, Placeable.PlacementScope layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Placeable.PlacementScope.placeRelative$default(layout, $placeable, 0, (int) this$0.offset.getValue().floatValue(), 0.0f, 4, null);
        return Unit.INSTANCE;
    }
}
