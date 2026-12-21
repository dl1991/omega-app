package com.mibot.core.cap.web.cdp;

import com.mibot.core.observation.ObservationKt;
import com.openminis.app.data.model.VoiceRole;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: CdpDoubleClick.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u001a,\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"mouseDoubleClick", "", "Lcom/mibot/core/cap/web/cdp/InputTrack;", "x", "", "y", "gapMs", "", "(Lcom/mibot/core/cap/web/cdp/InputTrack;DDJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CdpDoubleClickKt {

    /* JADX INFO: renamed from: com.mibot.core.cap.web.cdp.CdpDoubleClickKt$mouseDoubleClick$1, reason: invalid class name */
    /* JADX INFO: compiled from: CdpDoubleClick.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.cdp.CdpDoubleClickKt", f = "CdpDoubleClick.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 4, 4, 4}, l = {11, 12, 13, 14, 15, 16}, m = "mouseDoubleClick", n = {"$this$mouseDoubleClick", "x", "y", "gapMs", "$this$mouseDoubleClick", "x", "y", "gapMs", "$this$mouseDoubleClick", "x", "y", "gapMs", "$this$mouseDoubleClick", "x", "y", "$this$mouseDoubleClick", "x", "y"}, s = {"L$0", "D$0", "D$1", "J$0", "L$0", "D$0", "D$1", "J$0", "L$0", "D$0", "D$1", "J$0", "L$0", "D$0", "D$1", "L$0", "D$0", "D$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        double D$0;
        double D$1;
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CdpDoubleClickKt.mouseDoubleClick(null, 0.0d, 0.0d, 0L, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00f1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:28:0x0121 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x0122  */
    /* JADX WARN: Code duplicated, block: B:32:0x0138 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0139  */
    /* JADX WARN: Code duplicated, block: B:36:0x015f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x0178 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object mouseDoubleClick(InputTrack $this$mouseDoubleClick, double x, double y, long gapMs, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        InputTrack $this$mouseDoubleClick2;
        double x2;
        long gapMs2;
        double y2;
        InputTrack $this$mouseDoubleClick3;
        double x3;
        double y3;
        double y4;
        InputTrack $this$mouseDoubleClick4;
        double x4;
        InputTrack $this$mouseDoubleClick5;
        double x5;
        double y5;
        long gapMs3;
        double y6;
        InputTrack $this$mouseDoubleClick6;
        double x6;
        double y7;
        double x7;
        InputTrack $this$mouseDoubleClick7;
        InputTrack $this$mouseDoubleClick8;
        double x8;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                anonymousClass1.L$0 = $this$mouseDoubleClick;
                anonymousClass1.D$0 = x;
                anonymousClass1.D$1 = y;
                anonymousClass1.J$0 = gapMs;
                anonymousClass1.label = 1;
                if ($this$mouseDoubleClick.mouse$core("mouseMoved", x, y, VoiceRole.NONE, 0, 0, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $this$mouseDoubleClick2 = $this$mouseDoubleClick;
                x2 = x;
                gapMs2 = gapMs;
                y2 = y;
                anonymousClass1.L$0 = $this$mouseDoubleClick2;
                anonymousClass1.D$0 = x2;
                anonymousClass1.D$1 = y2;
                anonymousClass1.J$0 = gapMs2;
                anonymousClass1.label = 2;
                $this$mouseDoubleClick3 = $this$mouseDoubleClick2;
                x3 = x2;
                y3 = y2;
                if ($this$mouseDoubleClick2.mouse$core("mousePressed", x2, y2, "left", 1, 1, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                y4 = y3;
                $this$mouseDoubleClick4 = $this$mouseDoubleClick3;
                x4 = x3;
                anonymousClass1.L$0 = $this$mouseDoubleClick4;
                anonymousClass1.D$0 = x4;
                anonymousClass1.D$1 = y4;
                anonymousClass1.J$0 = gapMs2;
                anonymousClass1.label = 3;
                $this$mouseDoubleClick5 = $this$mouseDoubleClick4;
                x5 = x4;
                y5 = y4;
                if ($this$mouseDoubleClick4.mouse$core("mouseReleased", x4, y4, "left", 0, 1, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                gapMs3 = gapMs2;
                y6 = y5;
                $this$mouseDoubleClick6 = $this$mouseDoubleClick5;
                x6 = x5;
                anonymousClass1.L$0 = $this$mouseDoubleClick6;
                anonymousClass1.D$0 = x6;
                anonymousClass1.D$1 = y6;
                anonymousClass1.label = 4;
                if (DelayKt.delay(gapMs3, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                y7 = y6;
                x7 = x6;
                $this$mouseDoubleClick7 = $this$mouseDoubleClick6;
                anonymousClass1.L$0 = $this$mouseDoubleClick7;
                anonymousClass1.D$0 = x7;
                anonymousClass1.D$1 = y7;
                anonymousClass1.label = 5;
                $this$mouseDoubleClick8 = $this$mouseDoubleClick7;
                x8 = x7;
                if ($this$mouseDoubleClick7.mouse$core("mousePressed", x7, y7, "left", 1, 2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 6;
                if ($this$mouseDoubleClick8.mouse$core("mouseReleased", x8, y7, "left", 0, 2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                long gapMs4 = anonymousClass1.J$0;
                double y8 = anonymousClass1.D$1;
                double x9 = anonymousClass1.D$0;
                InputTrack $this$mouseDoubleClick9 = (InputTrack) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                gapMs2 = gapMs4;
                y2 = y8;
                $this$mouseDoubleClick2 = $this$mouseDoubleClick9;
                x2 = x9;
                anonymousClass1.L$0 = $this$mouseDoubleClick2;
                anonymousClass1.D$0 = x2;
                anonymousClass1.D$1 = y2;
                anonymousClass1.J$0 = gapMs2;
                anonymousClass1.label = 2;
                $this$mouseDoubleClick3 = $this$mouseDoubleClick2;
                x3 = x2;
                y3 = y2;
                if ($this$mouseDoubleClick2.mouse$core("mousePressed", x2, y2, "left", 1, 1, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                y4 = y3;
                $this$mouseDoubleClick4 = $this$mouseDoubleClick3;
                x4 = x3;
                anonymousClass1.L$0 = $this$mouseDoubleClick4;
                anonymousClass1.D$0 = x4;
                anonymousClass1.D$1 = y4;
                anonymousClass1.J$0 = gapMs2;
                anonymousClass1.label = 3;
                $this$mouseDoubleClick5 = $this$mouseDoubleClick4;
                x5 = x4;
                y5 = y4;
                if ($this$mouseDoubleClick4.mouse$core("mouseReleased", x4, y4, "left", 0, 1, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                gapMs3 = gapMs2;
                y6 = y5;
                $this$mouseDoubleClick6 = $this$mouseDoubleClick5;
                x6 = x5;
                anonymousClass1.L$0 = $this$mouseDoubleClick6;
                anonymousClass1.D$0 = x6;
                anonymousClass1.D$1 = y6;
                anonymousClass1.label = 4;
                if (DelayKt.delay(gapMs3, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                y7 = y6;
                x7 = x6;
                $this$mouseDoubleClick7 = $this$mouseDoubleClick6;
                anonymousClass1.L$0 = $this$mouseDoubleClick7;
                anonymousClass1.D$0 = x7;
                anonymousClass1.D$1 = y7;
                anonymousClass1.label = 5;
                $this$mouseDoubleClick8 = $this$mouseDoubleClick7;
                x8 = x7;
                if ($this$mouseDoubleClick7.mouse$core("mousePressed", x7, y7, "left", 1, 2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 6;
                if ($this$mouseDoubleClick8.mouse$core("mouseReleased", x8, y7, "left", 0, 2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 2:
                long gapMs5 = anonymousClass1.J$0;
                double y9 = anonymousClass1.D$1;
                double x10 = anonymousClass1.D$0;
                InputTrack $this$mouseDoubleClick10 = (InputTrack) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                gapMs2 = gapMs5;
                y4 = y9;
                $this$mouseDoubleClick4 = $this$mouseDoubleClick10;
                x4 = x10;
                anonymousClass1.L$0 = $this$mouseDoubleClick4;
                anonymousClass1.D$0 = x4;
                anonymousClass1.D$1 = y4;
                anonymousClass1.J$0 = gapMs2;
                anonymousClass1.label = 3;
                $this$mouseDoubleClick5 = $this$mouseDoubleClick4;
                x5 = x4;
                y5 = y4;
                if ($this$mouseDoubleClick4.mouse$core("mouseReleased", x4, y4, "left", 0, 1, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                gapMs3 = gapMs2;
                y6 = y5;
                $this$mouseDoubleClick6 = $this$mouseDoubleClick5;
                x6 = x5;
                anonymousClass1.L$0 = $this$mouseDoubleClick6;
                anonymousClass1.D$0 = x6;
                anonymousClass1.D$1 = y6;
                anonymousClass1.label = 4;
                if (DelayKt.delay(gapMs3, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                y7 = y6;
                x7 = x6;
                $this$mouseDoubleClick7 = $this$mouseDoubleClick6;
                anonymousClass1.L$0 = $this$mouseDoubleClick7;
                anonymousClass1.D$0 = x7;
                anonymousClass1.D$1 = y7;
                anonymousClass1.label = 5;
                $this$mouseDoubleClick8 = $this$mouseDoubleClick7;
                x8 = x7;
                if ($this$mouseDoubleClick7.mouse$core("mousePressed", x7, y7, "left", 1, 2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 6;
                if ($this$mouseDoubleClick8.mouse$core("mouseReleased", x8, y7, "left", 0, 2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 3:
                gapMs3 = anonymousClass1.J$0;
                y6 = anonymousClass1.D$1;
                x6 = anonymousClass1.D$0;
                $this$mouseDoubleClick6 = (InputTrack) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                anonymousClass1.L$0 = $this$mouseDoubleClick6;
                anonymousClass1.D$0 = x6;
                anonymousClass1.D$1 = y6;
                anonymousClass1.label = 4;
                if (DelayKt.delay(gapMs3, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                y7 = y6;
                x7 = x6;
                $this$mouseDoubleClick7 = $this$mouseDoubleClick6;
                anonymousClass1.L$0 = $this$mouseDoubleClick7;
                anonymousClass1.D$0 = x7;
                anonymousClass1.D$1 = y7;
                anonymousClass1.label = 5;
                $this$mouseDoubleClick8 = $this$mouseDoubleClick7;
                x8 = x7;
                if ($this$mouseDoubleClick7.mouse$core("mousePressed", x7, y7, "left", 1, 2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 6;
                if ($this$mouseDoubleClick8.mouse$core("mouseReleased", x8, y7, "left", 0, 2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 4:
                double y10 = anonymousClass1.D$1;
                double x11 = anonymousClass1.D$0;
                InputTrack $this$mouseDoubleClick11 = (InputTrack) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                y7 = y10;
                x7 = x11;
                $this$mouseDoubleClick7 = $this$mouseDoubleClick11;
                anonymousClass1.L$0 = $this$mouseDoubleClick7;
                anonymousClass1.D$0 = x7;
                anonymousClass1.D$1 = y7;
                anonymousClass1.label = 5;
                $this$mouseDoubleClick8 = $this$mouseDoubleClick7;
                x8 = x7;
                if ($this$mouseDoubleClick7.mouse$core("mousePressed", x7, y7, "left", 1, 2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 6;
                if ($this$mouseDoubleClick8.mouse$core("mouseReleased", x8, y7, "left", 0, 2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 5:
                double y11 = anonymousClass1.D$1;
                double x12 = anonymousClass1.D$0;
                InputTrack $this$mouseDoubleClick12 = (InputTrack) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                y7 = y11;
                x8 = x12;
                $this$mouseDoubleClick8 = $this$mouseDoubleClick12;
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 6;
                if ($this$mouseDoubleClick8.mouse$core("mouseReleased", x8, y7, "left", 0, 2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 6:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
