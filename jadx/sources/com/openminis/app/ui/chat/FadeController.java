package com.openminis.app.ui.chat;

import androidx.autofill.HintConstants;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import com.mibot.cap.phone.setup.RootControl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* JADX INFO: compiled from: StreamingFade.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0005J\u000e\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u0005JM\u0010\"\u001a\u00020#2=\u0010$\u001a9\b\u0001\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\t0&¢\u0006\f\b'\u0012\b\b(\u0012\u0004\b\b()\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0*\u0012\u0006\u0012\u0004\u0018\u00010\u00010%H\u0086@¢\u0006\u0002\u0010+J\u000e\u0010,\u001a\u00020\t2\u0006\u0010-\u001a\u00020\u0012JS\u0010.\u001a\u00020\u001d2K\u0010/\u001aG\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b'\u0012\b\b(\u0012\u0004\b\b(1\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b'\u0012\b\b(\u0012\u0004\b\b(2\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b'\u0012\b\b(\u0012\u0004\b\b(3\u0012\u0004\u0012\u00020\u001d00R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\fR\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/openminis/app/ui/chat/FadeController;", "", "<init>", "()V", "value", "", "lastPlainText", "getLastPlainText", "()Ljava/lang/String;", "", "hasSeenText", "getHasSeenText", "()Z", "rangesState", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "Lcom/openminis/app/ui/chat/FadeRange;", "rangeStartNanos", "Lkotlin/collections/ArrayDeque;", "", "alphas", "Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "", "", "getAlphas", "()Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "hasActiveRanges", "getHasActiveRanges", "wake", "Lkotlinx/coroutines/channels/Channel;", "", "seed", "plainText", "ingest", "newPlainText", "runTicks", "", "awaitFrame", "Lkotlin/Function2;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "onFrame", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tick", "nowNanos", "forEachActive", "block", "Lkotlin/Function3;", RootControl.KEY_START, "end", "alpha", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FadeController {
    public static final int $stable = 8;
    private boolean hasSeenText;
    private String lastPlainText = "";
    private final SnapshotStateList<FadeRange> rangesState = SnapshotStateKt.toMutableStateList(new ArrayList());
    private final ArrayDeque<Long> rangeStartNanos = new ArrayDeque<>();
    private final SnapshotStateMap<Integer, Float> alphas = new SnapshotStateMap<>();
    private final Channel<Unit> wake = ChannelKt.Channel$default(-1, null, null, 6, null);

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.FadeController$runTicks$1, reason: invalid class name */
    /* JADX INFO: compiled from: StreamingFade.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.FadeController", f = "StreamingFade.kt", i = {0, 0, 1, 1}, l = {318, 319}, m = "runTicks", n = {"this", "awaitFrame", "this", "awaitFrame"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FadeController.this.runTicks(null, this);
        }
    }

    public final String getLastPlainText() {
        return this.lastPlainText;
    }

    public final boolean getHasSeenText() {
        return this.hasSeenText;
    }

    public final SnapshotStateMap<Integer, Float> getAlphas() {
        return this.alphas;
    }

    public final boolean getHasActiveRanges() {
        return !this.rangesState.isEmpty();
    }

    public final void seed(String plainText) {
        Intrinsics.checkNotNullParameter(plainText, "plainText");
        this.hasSeenText = true;
        this.rangesState.clear();
        this.rangeStartNanos.clear();
        this.alphas.clear();
        this.lastPlainText = plainText;
    }

    public final void ingest(String newPlainText) {
        Intrinsics.checkNotNullParameter(newPlainText, "newPlainText");
        int absStart = 1;
        this.hasSeenText = true;
        if (Intrinsics.areEqual(newPlainText, this.lastPlainText)) {
            return;
        }
        int i = 0;
        if (!StringsKt.startsWith$default(newPlainText, this.lastPlainText, false, 2, (Object) null)) {
            this.rangesState.clear();
            this.rangeStartNanos.clear();
            this.alphas.clear();
            this.lastPlainText = newPlainText;
            return;
        }
        int base = this.lastPlainText.length();
        String suffix = newPlainText.substring(base);
        Intrinsics.checkNotNullExpressionValue(suffix, "substring(...)");
        this.lastPlainText = newPlainText;
        if (suffix.length() == 0) {
            return;
        }
        List<IntRange> words = new ArrayList();
        boolean inWord = false;
        int wordStart = 0;
        int length = suffix.length();
        for (int i2 = 0; i2 < length; i2++) {
            char c = suffix.charAt(i2);
            boolean isWs = CharsKt.isWhitespace(c);
            if (!isWs && !inWord) {
                wordStart = i2;
                inWord = true;
            } else if (isWs && inWord) {
                words.add(RangesKt.until(wordStart, i2));
                inWord = false;
            }
        }
        if (inWord) {
            words.add(RangesKt.until(wordStart, suffix.length()));
        }
        if (words.isEmpty()) {
            return;
        }
        int totalWords = words.size() + this.rangesState.size();
        if (totalWords > 160) {
            this.rangesState.clear();
            this.rangeStartNanos.clear();
            this.alphas.clear();
            return;
        }
        long perWordStaggerMs = StreamingFadeKt.perWordStaggerMs(words.size());
        for (IntRange wr : words) {
            int idx = i;
            int i3 = i + absStart;
            int absStart2 = base + wr.getFirst();
            int absEnd = base + wr.getLast() + 1;
            int base2 = base;
            long staggerMs = ((long) idx) * perWordStaggerMs;
            this.rangesState.add(new FadeRange(absStart2, absEnd, staggerMs));
            this.rangeStartNanos.addLast(Long.valueOf(System.nanoTime()));
            base = base2;
            absStart = 1;
            suffix = suffix;
            words = words;
            i = i3;
        }
        this.wake.mo14678trySendJP2dKIU(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x005f  */
    /* JADX WARN: Code duplicated, block: B:22:0x006c  */
    /* JADX WARN: Code duplicated, block: B:24:0x007b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x007c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0080  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007c -> B:16:0x004c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0080 -> B:16:0x004c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object runTicks(kotlin.jvm.functions.Function2<? super kotlin.jvm.functions.Function1<? super java.lang.Long, java.lang.Boolean>, ? super kotlin.coroutines.Continuation<? super java.lang.Boolean>, ? extends java.lang.Object> r8, kotlin.coroutines.Continuation<?> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.openminis.app.ui.chat.FadeController.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r9
            com.openminis.app.ui.chat.FadeController$runTicks$1 r0 = (com.openminis.app.ui.chat.FadeController.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r1 = r0.label
            int r1 = r1 - r2
            r0.label = r1
            goto L19
        L14:
            com.openminis.app.ui.chat.FadeController$runTicks$1 r0 = new com.openminis.app.ui.chat.FadeController$runTicks$1
            r0.<init>(r9)
        L19:
            java.lang.Object r1 = r0.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r0.label
            switch(r3) {
                case 0: goto L47;
                case 1: goto L38;
                case 2: goto L2c;
                default: goto L24;
            }
        L24:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L2c:
            java.lang.Object r8 = r0.L$1
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            java.lang.Object r3 = r0.L$0
            com.openminis.app.ui.chat.FadeController r3 = (com.openminis.app.ui.chat.FadeController) r3
            kotlin.ResultKt.throwOnFailure(r1)
            goto L7f
        L38:
            java.lang.Object r8 = r0.L$1
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            java.lang.Object r3 = r0.L$0
            com.openminis.app.ui.chat.FadeController r3 = (com.openminis.app.ui.chat.FadeController) r3
            kotlin.ResultKt.throwOnFailure(r1)
            r4 = r3
            r3 = r2
            r2 = r1
            goto L64
        L47:
            kotlin.ResultKt.throwOnFailure(r1)
            r3 = r7
        L4b:
        L4c:
            com.openminis.app.ui.chat.FadeController$runTicks$2 r4 = new com.openminis.app.ui.chat.FadeController$runTicks$2
            r4.<init>(r3)
            r0.L$0 = r3
            r0.L$1 = r8
            r5 = 1
            r0.label = r5
            java.lang.Object r4 = r8.invoke(r4, r0)
            if (r4 != r2) goto L5f
            return r2
        L5f:
            r6 = r2
            r2 = r1
            r1 = r4
            r4 = r3
            r3 = r6
        L64:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L80
            kotlinx.coroutines.channels.Channel<kotlin.Unit> r1 = r4.wake
            r0.L$0 = r4
            r0.L$1 = r8
            r5 = 2
            r0.label = r5
            java.lang.Object r1 = r1.receive(r0)
            if (r1 != r3) goto L7c
            return r3
        L7c:
            r1 = r2
            r2 = r3
            r3 = r4
        L7f:
            goto L4b
        L80:
            r1 = r2
            r2 = r3
            r3 = r4
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.FadeController.runTicks(kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.FadeController$runTicks$2, reason: invalid class name */
    /* JADX INFO: compiled from: StreamingFade.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Long, Boolean> {
        AnonymousClass2(Object obj) {
            super(1, obj, FadeController.class, "tick", "tick(J)Z", 0);
        }

        public final Boolean invoke(long p0) {
            return Boolean.valueOf(((FadeController) this.receiver).tick(p0));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Long l) {
            return invoke(l.longValue());
        }
    }

    public final boolean tick(long nowNanos) {
        float t;
        if (this.rangesState.isEmpty()) {
            return false;
        }
        List finished = new ArrayList();
        int size = this.rangesState.size();
        for (int i = 0; i < size; i++) {
            FadeRange r = this.rangesState.get(i);
            long startNs = this.rangeStartNanos.get(i).longValue();
            long elapsedMs = ((nowNanos - startNs) / 1000000) - r.getStaggerMs();
            if (elapsedMs <= 0) {
                t = 0.0f;
            } else if (elapsedMs >= 450) {
                t = 1.0f;
            } else {
                float t2 = elapsedMs / 450;
                float inv = 1.0f - t2;
                t = 1.0f - ((inv * inv) * inv);
            }
            this.alphas.put(Integer.valueOf(r.getStart()), Float.valueOf(t));
            if (t >= 1.0f) {
                finished.add(Integer.valueOf(i));
            }
        }
        Iterator it = CollectionsKt.asReversedMutable(finished).iterator();
        while (it.hasNext()) {
            int i2 = ((Number) it.next()).intValue();
            FadeRange r2 = this.rangesState.remove(i2);
            this.rangeStartNanos.remove(i2);
            this.alphas.remove(Integer.valueOf(r2.getStart()));
        }
        return !this.rangesState.isEmpty();
    }

    public final void forEachActive(Function3<? super Integer, ? super Integer, ? super Float, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        for (FadeRange r : this.rangesState) {
            Integer numValueOf = Integer.valueOf(r.getStart());
            Integer numValueOf2 = Integer.valueOf(r.getEnd());
            Float f = this.alphas.get(Integer.valueOf(r.getStart()));
            block.invoke(numValueOf, numValueOf2, Float.valueOf(f != null ? f.floatValue() : 0.0f));
        }
    }
}
