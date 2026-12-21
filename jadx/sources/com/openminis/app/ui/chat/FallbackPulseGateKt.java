package com.openminis.app.ui.chat;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* JADX INFO: compiled from: FallbackPulseGate.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0000\u001a&\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0080@¢\u0006\u0002\u0010\u000b\u001a\u0018\u0010\f\u001a\u00020\n*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0000\"\u000e\u0010\u0005\u001a\u00020\u0003X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0003X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"shouldPulse", "", "current", "", "baseline", "FALLBACK_PULSE_COUNT", "FALLBACK_PULSE_HALF_MS", "runFallbackPulse", "", "alpha", "Lcom/openminis/app/ui/chat/PulseAlpha;", "(IILcom/openminis/app/ui/chat/PulseAlpha;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "asPulseAlpha", "Landroidx/compose/animation/core/Animatable;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class FallbackPulseGateKt {
    public static final int FALLBACK_PULSE_COUNT = 3;
    public static final int FALLBACK_PULSE_HALF_MS = 350;

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.FallbackPulseGateKt$runFallbackPulse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FallbackPulseGate.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.FallbackPulseGateKt", f = "FallbackPulseGate.kt", i = {0, 0, 0, 1, 2}, l = {58, LockFreeTaskQueueCore.CLOSED_SHIFT, 62}, m = "runFallbackPulse", n = {"alpha", "current", "baseline", "alpha", "alpha"}, s = {"L$0", "I$0", "I$1", "L$0", "L$0"})
    static final class C18411 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C18411(Continuation<? super C18411> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FallbackPulseGateKt.runFallbackPulse(0, 0, null, this);
        }
    }

    public static final boolean shouldPulse(int current, int baseline) {
        return current > baseline;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0082  */
    /* JADX WARN: Code duplicated, block: B:29:0x0085  */
    /* JADX WARN: Code duplicated, block: B:31:0x0088  */
    /* JADX WARN: Code duplicated, block: B:33:0x009a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x009b  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ad A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00ab -> B:38:0x00ae). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object runFallbackPulse(int r9, int r10, com.openminis.app.ui.chat.PulseAlpha r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            boolean r0 = r12 instanceof com.openminis.app.ui.chat.FallbackPulseGateKt.C18411
            if (r0 == 0) goto L14
            r0 = r12
            com.openminis.app.ui.chat.FallbackPulseGateKt$runFallbackPulse$1 r0 = (com.openminis.app.ui.chat.FallbackPulseGateKt.C18411) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r1 = r0.label
            int r1 = r1 - r2
            r0.label = r1
            goto L19
        L14:
            com.openminis.app.ui.chat.FallbackPulseGateKt$runFallbackPulse$1 r0 = new com.openminis.app.ui.chat.FallbackPulseGateKt$runFallbackPulse$1
            r0.<init>(r12)
        L19:
            java.lang.Object r1 = r0.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r0.label
            r4 = 3
            r5 = 0
            r6 = 1
            r7 = 0
            switch(r3) {
                case 0: goto L57;
                case 1: goto L4b;
                case 2: goto L3e;
                case 3: goto L30;
                default: goto L28;
            }
        L28:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L30:
            r9 = 0
            int r10 = r0.I$1
            int r11 = r0.I$0
            java.lang.Object r3 = r0.L$0
            com.openminis.app.ui.chat.PulseAlpha r3 = (com.openminis.app.ui.chat.PulseAlpha) r3
            kotlin.ResultKt.throwOnFailure(r1)
            goto Lae
        L3e:
            r9 = 0
            int r10 = r0.I$1
            int r11 = r0.I$0
            java.lang.Object r3 = r0.L$0
            com.openminis.app.ui.chat.PulseAlpha r3 = (com.openminis.app.ui.chat.PulseAlpha) r3
            kotlin.ResultKt.throwOnFailure(r1)
            goto L9f
        L4b:
            int r9 = r0.I$1
            int r10 = r0.I$0
            java.lang.Object r11 = r0.L$0
            com.openminis.app.ui.chat.PulseAlpha r11 = (com.openminis.app.ui.chat.PulseAlpha) r11
            kotlin.ResultKt.throwOnFailure(r1)
            goto L79
        L57:
            kotlin.ResultKt.throwOnFailure(r1)
            float r3 = r11.getValue()
            int r3 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r3 != 0) goto L64
            r3 = r6
            goto L65
        L64:
            r3 = r5
        L65:
            if (r3 != 0) goto L7c
            r0.L$0 = r11
            r0.I$0 = r9
            r0.I$1 = r10
            r0.label = r6
            java.lang.Object r3 = r11.snapTo(r7, r0)
            if (r3 != r2) goto L76
            return r2
        L76:
            r8 = r10
            r10 = r9
            r9 = r8
        L79:
            r8 = r10
            r10 = r9
            r9 = r8
        L7c:
            boolean r3 = shouldPulse(r9, r10)
            if (r3 != 0) goto L85
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        L85:
            r9 = r4
        L86:
            if (r5 >= r9) goto Lb4
            r10 = 0
            r0.L$0 = r11
            r0.I$0 = r9
            r0.I$1 = r5
            r3 = 2
            r0.label = r3
            r3 = 1065353216(0x3f800000, float:1.0)
            java.lang.Object r3 = r11.animateTo(r3, r0)
            if (r3 != r2) goto L9b
            return r2
        L9b:
            r3 = r11
            r11 = r9
            r9 = r10
            r10 = r5
        L9f:
            r0.L$0 = r3
            r0.I$0 = r11
            r0.I$1 = r10
            r0.label = r4
            java.lang.Object r5 = r3.animateTo(r7, r0)
            if (r5 != r2) goto Lae
            return r2
        Lae:
            int r5 = r10 + 1
            r9 = r11
            r11 = r3
            goto L86
        Lb4:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.FallbackPulseGateKt.runFallbackPulse(int, int, com.openminis.app.ui.chat.PulseAlpha, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final PulseAlpha asPulseAlpha(final Animatable<Float, AnimationVector1D> animatable) {
        Intrinsics.checkNotNullParameter(animatable, "<this>");
        return new PulseAlpha() { // from class: com.openminis.app.ui.chat.FallbackPulseGateKt.asPulseAlpha.1
            @Override // com.openminis.app.ui.chat.PulseAlpha
            public float getValue() {
                return animatable.getValue().floatValue();
            }

            @Override // com.openminis.app.ui.chat.PulseAlpha
            public Object animateTo(float target, Continuation<? super Unit> continuation) {
                Animatable<Float, AnimationVector1D> animatable2 = animatable;
                Object objAnimateTo = animatable2.animateTo(Boxing.boxFloat(target), (4 & 2) != 0 ? animatable2.defaultSpringSpec : AnimationSpecKt.tween$default(FallbackPulseGateKt.FALLBACK_PULSE_HALF_MS, 0, null, 6, null), (4 & 4) != 0 ? animatable2.getVelocity() : null, (4 & 8) != 0 ? null : null, continuation);
                return objAnimateTo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnimateTo : Unit.INSTANCE;
            }

            @Override // com.openminis.app.ui.chat.PulseAlpha
            public Object snapTo(float target, Continuation<? super Unit> continuation) {
                Object objSnapTo = animatable.snapTo(Boxing.boxFloat(target), continuation);
                return objSnapTo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSnapTo : Unit.INSTANCE;
            }
        };
    }
}
