package com.mibot.cap.phone.a11y;

import androidx.core.view.MotionEventCompat;
import com.mibot.cap.phone.shell.MainScreenWatch;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ChangeWait.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jv\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\"\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000e2\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0012H\u0086@¢\u0006\u0002\u0010\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/mibot/cap/phone/a11y/ChangeWait;", "", "<init>", "()V", "POLL_MS", "", "QUIET_MS", "CAP_MS", "MIN_SLEEP_MS", "awaitStableChange", "", MainScreenWatch.KEY_NOW, "Lkotlin/Function0;", "sleep", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "frame", "", "quietForMs", "treeChanged", "beforeFrame", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;[ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChangeWait {
    public static final int $stable = 0;
    public static final long CAP_MS = 2500;
    public static final ChangeWait INSTANCE = new ChangeWait();
    private static final long MIN_SLEEP_MS = 10;
    public static final long POLL_MS = 150;
    public static final long QUIET_MS = 400;

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.ChangeWait$awaitStableChange$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChangeWait.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.ChangeWait", f = "ChangeWait.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {MotionEventCompat.AXIS_GENERIC_11}, m = "awaitStableChange", n = {MainScreenWatch.KEY_NOW, "sleep", "frame", "quietForMs", "treeChanged", "beforeFrame", "prev", "deadline"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChangeWait.this.awaitStableChange(null, null, null, null, null, null, this);
        }
    }

    private ChangeWait() {
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00c2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:20:0x00de  */
    /* JADX WARN: Code duplicated, block: B:21:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:23:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:28:0x00f8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:34:0x0107 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0109 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:36:0x010b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0117 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:46:0x0132  */
    /* JADX WARN: Code duplicated, block: B:47:0x0134  */
    /* JADX WARN: Code duplicated, block: B:51:0x0144  */
    /* JADX WARN: Code duplicated, block: B:54:0x014b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0154  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x00c3 -> B:18:0x00c6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object awaitStableChange(kotlin.jvm.functions.Function0<java.lang.Long> r27, kotlin.jvm.functions.Function2<? super java.lang.Long, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r28, kotlin.jvm.functions.Function0<int[]> r29, kotlin.jvm.functions.Function0<java.lang.Long> r30, kotlin.jvm.functions.Function0<java.lang.Boolean> r31, int[] r32, kotlin.coroutines.Continuation<? super java.lang.Boolean> r33) {
        /*
            Method dump skipped, instruction units count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.phone.a11y.ChangeWait.awaitStableChange(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, int[], kotlin.coroutines.Continuation):java.lang.Object");
    }
}
