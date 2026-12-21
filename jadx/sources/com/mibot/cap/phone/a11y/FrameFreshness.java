package com.mibot.cap.phone.a11y;

import com.mibot.cap.phone.shell.MainScreenWatch;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FrameFreshness.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jb\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\"\u0010\u000b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\n2\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0012J%\u0010\u0013\u001a\u00020\u00142\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/mibot/cap/phone/a11y/FrameFreshness;", "", "<init>", "()V", "FRAME_WAIT_MS", "", "POLL_MS", "awaitNewFrame", "", MainScreenWatch.KEY_NOW, "Lkotlin/Function0;", "sleep", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "frameAt", "since", "timeoutMs", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "serve", "Lcom/mibot/cap/phone/a11y/FrameFreshness$Serve;", "(Lkotlin/jvm/functions/Function0;Ljava/lang/Long;)Lcom/mibot/cap/phone/a11y/FrameFreshness$Serve;", "Serve", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FrameFreshness {
    public static final int $stable = 0;
    public static final long FRAME_WAIT_MS = 1500;
    public static final FrameFreshness INSTANCE = new FrameFreshness();
    public static final long POLL_MS = 60;

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.FrameFreshness$awaitNewFrame$1, reason: invalid class name */
    /* JADX INFO: compiled from: FrameFreshness.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.FrameFreshness", f = "FrameFreshness.kt", i = {0, 0, 0, 0, 0}, l = {22}, m = "awaitNewFrame", n = {MainScreenWatch.KEY_NOW, "sleep", "frameAt", "since", "deadline"}, s = {"L$0", "L$1", "L$2", "J$0", "J$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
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
            return FrameFreshness.this.awaitNewFrame(null, null, null, 0L, 0L, this);
        }
    }

    private FrameFreshness() {
    }

    public static /* synthetic */ Object awaitNewFrame$default(FrameFreshness frameFreshness, Function0 function0, Function2 function2, Function0 function1, long j, long j2, Continuation continuation, int i, Object obj) {
        long j3;
        if ((i & 16) == 0) {
            j3 = j2;
        } else {
            j3 = 1500;
        }
        return frameFreshness.awaitNewFrame(function0, function2, function1, j, j3, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006d  */
    /* JADX WARN: Code duplicated, block: B:17:0x0072  */
    /* JADX WARN: Code duplicated, block: B:22:0x007e  */
    /* JADX WARN: Code duplicated, block: B:24:0x008c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0092  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00bd -> B:30:0x00bf). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object awaitNewFrame(kotlin.jvm.functions.Function0<java.lang.Long> r17, kotlin.jvm.functions.Function2<? super java.lang.Long, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r18, kotlin.jvm.functions.Function0<java.lang.Long> r19, long r20, long r22, kotlin.coroutines.Continuation<? super java.lang.Boolean> r24) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.phone.a11y.FrameFreshness.awaitNewFrame(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Serve serve(Function0<Long> frameAt, Long since) {
        Intrinsics.checkNotNullParameter(frameAt, "frameAt");
        if (since != null) {
            Long lInvoke = frameAt.invoke();
            if ((lInvoke != null ? lInvoke.longValue() : 0L) <= since.longValue()) {
                return Serve.Guarded;
            }
        }
        return Serve.Fresh;
    }

    /* JADX INFO: compiled from: FrameFreshness.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/mibot/cap/phone/a11y/FrameFreshness$Serve;", "", "<init>", "(Ljava/lang/String;I)V", "Fresh", "Guarded", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Serve {
        Fresh,
        Guarded;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Serve> getEntries() {
            return $ENTRIES;
        }
    }
}
