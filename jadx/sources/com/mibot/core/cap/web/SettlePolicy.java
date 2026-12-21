package com.mibot.core.cap.web;

import androidx.autofill.HintConstants;
import androidx.core.view.MotionEventCompat;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: SettlePolicy.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Ju\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u000721\u0010\t\u001a-\b\u0001\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010\u0013Jh\u0010\u0014\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072*\u0010\u0015\u001a&\b\u0001\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00170\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00162\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/mibot/core/cap/web/SettlePolicy;", "", "<init>", "()V", "settle", "", "clock", "Lkotlin/Function0;", "", "domQuiet", "Lkotlin/Function2;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "capMs", "Lkotlin/coroutines/Continuation;", "networkBusy", "domCapMs", "netCapMs", "pollMs", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;JJJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "contentStable", "sample", "Lkotlin/Function1;", "Lkotlin/Pair;", "", "intervalMs", "stableIntervals", "emptyIntervals", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;JIIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SettlePolicy {
    public static final SettlePolicy INSTANCE = new SettlePolicy();

    /* JADX INFO: renamed from: com.mibot.core.cap.web.SettlePolicy$contentStable$1, reason: invalid class name */
    /* JADX INFO: compiled from: SettlePolicy.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.SettlePolicy", f = "SettlePolicy.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {MotionEventCompat.AXIS_GENERIC_15, 50, 51}, m = "contentStable", n = {"clock", "sample", "intervalMs", "stableIntervals", "emptyIntervals", "deadline", "clock", "sample", "last", "intervalMs", "stableIntervals", "emptyIntervals", "deadline", "same", "clock", "sample", "last", "intervalMs", "stableIntervals", "emptyIntervals", "deadline", "same"}, s = {"L$0", "L$1", "J$0", "I$0", "I$1", "J$1", "L$0", "L$1", "L$2", "J$0", "I$0", "I$1", "J$1", "I$2", "L$0", "L$1", "L$2", "J$0", "I$0", "I$1", "J$1", "I$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SettlePolicy.this.contentStable(null, null, 0L, 0, 0, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.SettlePolicy$settle$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettlePolicy.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.SettlePolicy", f = "SettlePolicy.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {21, 25, MotionEventCompat.AXIS_RELATIVE_Y}, m = "settle", n = {"clock", "domQuiet", "networkBusy", "domCapMs", "pollMs", "deadline", "clock", "domQuiet", "networkBusy", "domCapMs", "pollMs", "deadline"}, s = {"L$0", "L$1", "L$2", "J$0", "J$1", "J$2", "L$0", "L$1", "L$2", "J$0", "J$1", "J$2"})
    static final class C11921 extends ContinuationImpl {
        long J$0;
        long J$1;
        long J$2;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C11921(Continuation<? super C11921> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SettlePolicy.this.settle(null, null, null, 0L, 0L, 0L, this);
        }
    }

    private SettlePolicy() {
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:36:0x0109 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:? A[LOOP:0: B:22:0x00a9->B:44:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object settle(Function0<Long> function0, Function2<? super Long, ? super Continuation<? super Boolean>, ? extends Object> function2, Function0<Boolean> function1, long j, long netCapMs, long j2, Continuation<? super Boolean> continuation) {
        C11921 c11921;
        Function2<? super Long, ? super Continuation<? super Boolean>, ? extends Object> function3;
        long domCapMs;
        long pollMs;
        Function0<Long> function4;
        Function0<Boolean> function5;
        long deadline;
        long left;
        Long lBoxLong;
        if (continuation instanceof C11921) {
            c11921 = (C11921) continuation;
            if ((c11921.label & Integer.MIN_VALUE) != 0) {
                c11921.label -= Integer.MIN_VALUE;
            } else {
                c11921 = new C11921(continuation);
            }
        } else {
            c11921 = new C11921(continuation);
        }
        Object $result = c11921.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11921.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                function3 = function2;
                domCapMs = j;
                pollMs = j2;
                function4 = function0;
                function5 = function1;
                deadline = netCapMs + function4.invoke().longValue();
                Long lBoxLong2 = Boxing.boxLong(domCapMs);
                c11921.L$0 = function4;
                c11921.L$1 = function3;
                c11921.L$2 = function5;
                c11921.J$0 = domCapMs;
                c11921.J$1 = pollMs;
                c11921.J$2 = deadline;
                c11921.label = 1;
                if (function3.invoke(lBoxLong2, c11921) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (!function5.invoke().booleanValue()) {
                    return Boxing.boxBoolean(true);
                }
                while (function5.invoke().booleanValue()) {
                    if (function4.invoke().longValue() >= deadline) {
                        return Boxing.boxBoolean(false);
                    }
                    c11921.L$0 = function4;
                    c11921.L$1 = function3;
                    c11921.L$2 = function5;
                    c11921.J$0 = domCapMs;
                    c11921.J$1 = pollMs;
                    c11921.J$2 = deadline;
                    c11921.label = 2;
                    if (DelayKt.delay(pollMs, c11921) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                left = deadline - function4.invoke().longValue();
                if (left > 0) {
                    lBoxLong = Boxing.boxLong(Math.min(left, domCapMs));
                    c11921.L$0 = null;
                    c11921.L$1 = null;
                    c11921.L$2 = null;
                    c11921.label = 3;
                    if (function3.invoke(lBoxLong, c11921) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Boxing.boxBoolean(true);
            case 1:
                deadline = c11921.J$2;
                pollMs = c11921.J$1;
                domCapMs = c11921.J$0;
                function5 = (Function0) c11921.L$2;
                function3 = (Function2) c11921.L$1;
                function4 = (Function0) c11921.L$0;
                ResultKt.throwOnFailure($result);
                if (!function5.invoke().booleanValue()) {
                    return Boxing.boxBoolean(true);
                }
                while (function5.invoke().booleanValue()) {
                    if (function4.invoke().longValue() >= deadline) {
                        return Boxing.boxBoolean(false);
                    }
                    c11921.L$0 = function4;
                    c11921.L$1 = function3;
                    c11921.L$2 = function5;
                    c11921.J$0 = domCapMs;
                    c11921.J$1 = pollMs;
                    c11921.J$2 = deadline;
                    c11921.label = 2;
                    if (DelayKt.delay(pollMs, c11921) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                left = deadline - function4.invoke().longValue();
                if (left > 0) {
                    lBoxLong = Boxing.boxLong(Math.min(left, domCapMs));
                    c11921.L$0 = null;
                    c11921.L$1 = null;
                    c11921.L$2 = null;
                    c11921.label = 3;
                    if (function3.invoke(lBoxLong, c11921) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Boxing.boxBoolean(true);
            case 2:
                deadline = c11921.J$2;
                pollMs = c11921.J$1;
                domCapMs = c11921.J$0;
                function5 = (Function0) c11921.L$2;
                function3 = (Function2) c11921.L$1;
                function4 = (Function0) c11921.L$0;
                ResultKt.throwOnFailure($result);
                while (function5.invoke().booleanValue()) {
                    if (function4.invoke().longValue() >= deadline) {
                        return Boxing.boxBoolean(false);
                    }
                    c11921.L$0 = function4;
                    c11921.L$1 = function3;
                    c11921.L$2 = function5;
                    c11921.J$0 = domCapMs;
                    c11921.J$1 = pollMs;
                    c11921.J$2 = deadline;
                    c11921.label = 2;
                    if (DelayKt.delay(pollMs, c11921) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                left = deadline - function4.invoke().longValue();
                if (left > 0) {
                    lBoxLong = Boxing.boxLong(Math.min(left, domCapMs));
                    c11921.L$0 = null;
                    c11921.L$1 = null;
                    c11921.L$2 = null;
                    c11921.label = 3;
                    if (function3.invoke(lBoxLong, c11921) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Boxing.boxBoolean(true);
            case 3:
                ResultKt.throwOnFailure($result);
                return Boxing.boxBoolean(true);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:27:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00fb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:33:0x011f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x0120  */
    /* JADX WARN: Code duplicated, block: B:39:0x0138  */
    /* JADX WARN: Code duplicated, block: B:41:0x0140  */
    /* JADX WARN: Code duplicated, block: B:42:0x0143  */
    /* JADX WARN: Code duplicated, block: B:45:0x0154  */
    /* JADX WARN: Code duplicated, block: B:46:0x0156  */
    /* JADX WARN: Code duplicated, block: B:48:0x0159  */
    /* JADX WARN: Code duplicated, block: B:50:0x0160  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0120 -> B:35:0x012d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object contentStable(kotlin.jvm.functions.Function0<java.lang.Long> r23, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.Integer, java.lang.Integer>>, ? extends java.lang.Object> r24, long r25, int r27, int r28, long r29, kotlin.coroutines.Continuation<? super java.lang.Boolean> r31) {
        /*
            Method dump skipped, instruction units count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.cap.web.SettlePolicy.contentStable(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, long, int, int, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
