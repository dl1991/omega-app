package com.openminis.app.ui.chat.share;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.openminis.app.speech.correction.VoiceCorrectionDb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: ChatShareSelectionScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes31.dex */
@Metadata(k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
final class ChatShareSelectionScreenKt$ChatShareDragStrip$1$1 implements PointerInputEventHandler {
    final /* synthetic */ List<ChatShareCell> $cells;
    final /* synthetic */ float $edge;
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ Function1<Set<String>, Unit> $onSelection;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ Function0<Set<String>> $selection;

    /* JADX WARN: Multi-variable type inference failed */
    ChatShareSelectionScreenKt$ChatShareDragStrip$1$1(List<ChatShareCell> list, Function0<? extends Set<String>> function0, CoroutineScope coroutineScope, LazyListState lazyListState, Function1<? super Set<String>, Unit> function1, float f) {
        this.$cells = list;
        this.$selection = function0;
        this.$scope = coroutineScope;
        this.$listState = lazyListState;
        this.$onSelection = function1;
        this.$edge = f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer invoke$indexAt(LazyListState $listState, float y) {
        Object element$iv;
        LazyListItemInfo it;
        int top;
        LazyListLayoutInfo info = $listState.getLayoutInfo();
        Iterable $this$firstOrNull$iv = info.getVisibleItemsInfo();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (LazyListItemInfo) element$iv;
            top = it.getOffset() - info.getViewportStartOffset();
        } while (!(y >= ((float) top) && y < ((float) (it.getSize() + top))));
        LazyListItemInfo lazyListItemInfo = (LazyListItemInfo) element$iv;
        if (lazyListItemInfo != null) {
            return Integer.valueOf(lazyListItemInfo.getIndex());
        }
        return null;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$ChatShareDragStrip$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatShareSelectionScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$ChatShareDragStrip$1$1$1", f = "ChatShareSelectionScreen.kt", i = {0, VoiceCorrectionDb.SCHEMA_VERSION}, l = {465, 497}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "autoScroll"}, s = {"L$0", "L$0"})
    static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<ChatShareCell> $cells;
        final /* synthetic */ float $edge;
        final /* synthetic */ LazyListState $listState;
        final /* synthetic */ Function1<Set<String>, Unit> $onSelection;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ Function0<Set<String>> $selection;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(List<ChatShareCell> list, Function0<? extends Set<String>> function0, CoroutineScope coroutineScope, LazyListState lazyListState, Function1<? super Set<String>, Unit> function1, float f, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$cells = list;
            this.$selection = function0;
            this.$scope = coroutineScope;
            this.$listState = lazyListState;
            this.$onSelection = function1;
            this.$edge = f;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.$cells, this.$selection, this.$scope, this.$listState, this.$onSelection, this.$edge, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
            return create(awaitPointerEventScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0070  */
        /* JADX WARN: Code duplicated, block: B:23:0x0082  */
        /* JADX WARN: Code duplicated, block: B:25:0x0085  */
        /* JADX WARN: Code duplicated, block: B:27:0x0088  */
        /* JADX WARN: Code duplicated, block: B:29:0x00c9  */
        /* JADX WARN: Code duplicated, block: B:30:0x00cb  */
        /* JADX WARN: Code duplicated, block: B:33:0x00ef  */
        /* JADX WARN: Code duplicated, block: B:34:0x00f1  */
        /* JADX WARN: Code duplicated, block: B:38:0x012e  */
        /* JADX WARN: Code duplicated, block: B:39:0x0131  */
        /* JADX WARN: Code duplicated, block: B:42:0x015a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:45:0x0163  */
        /* JADX WARN: Code duplicated, block: B:51:0x0171  */
        /* JADX WARN: Code duplicated, block: B:53:0x0177  */
        public final Object invokeSuspend(Object $result) throws Throwable {
            AwaitPointerEventScope $this$awaitEachGesture;
            Object $result2;
            Object $result3;
            PointerInputChange down;
            Integer numInvoke$indexAt;
            final int start;
            boolean z;
            boolean on;
            boolean z2;
            boolean z3;
            Job autoScroll;
            final boolean z4;
            Object $result4;
            Job autoScroll2;
            Throwable th;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    AwaitPointerEventScope $this$awaitEachGesture2 = (AwaitPointerEventScope) this.L$0;
                    this.L$0 = $this$awaitEachGesture2;
                    this.label = 1;
                    Object objAwaitFirstDown$default = TapGestureDetectorKt.awaitFirstDown$default($this$awaitEachGesture2, false, (PointerEventPass) null, (Continuation) this, 3, (Object) null);
                    if (objAwaitFirstDown$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $this$awaitEachGesture = $this$awaitEachGesture2;
                    $result2 = $result;
                    $result3 = objAwaitFirstDown$default;
                    down = (PointerInputChange) $result3;
                    LazyListState lazyListState = this.$listState;
                    long arg0$iv = down.getPosition-F1C5BW0();
                    int bits$iv$iv$iv = (int) (arg0$iv & 4294967295L);
                    numInvoke$indexAt = ChatShareSelectionScreenKt$ChatShareDragStrip$1$1.invoke$indexAt(lazyListState, Float.intBitsToFloat(bits$iv$iv$iv));
                    if (numInvoke$indexAt != null) {
                        return Unit.INSTANCE;
                    }
                    start = numInvoke$indexAt.intValue();
                    if (start >= 0 || start >= this.$cells.size()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        return Unit.INSTANCE;
                    }
                    final Set base = (Set) this.$selection.invoke();
                    on = !base.contains(this.$cells.get(start).getId());
                    final Ref.IntRef current = new Ref.IntRef();
                    current.element = start;
                    final Ref.FloatRef fingerY = new Ref.FloatRef();
                    long arg0$iv2 = down.getPosition-F1C5BW0();
                    int bits$iv$iv$iv2 = (int) (arg0$iv2 & 4294967295L);
                    fingerY.element = Float.intBitsToFloat(bits$iv$iv$iv2);
                    if (on) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invokeSuspend$apply(start, current, z2, base, this.$selection, this.$onSelection, this.$cells);
                    CoroutineScope coroutineScope = this.$scope;
                    float f = this.$edge;
                    LazyListState lazyListState2 = this.$listState;
                    if (on) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    AwaitPointerEventScope awaitPointerEventScope = $this$awaitEachGesture;
                    autoScroll = BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C00051($this$awaitEachGesture, fingerY, f, lazyListState2, current, start, z3, base, this.$selection, this.$onSelection, this.$cells, null), 3, (Object) null);
                    try {
                        long j = down.getId-J3iCeTQ();
                        final LazyListState lazyListState3 = this.$listState;
                        if (on) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        final Function0<Set<String>> function0 = this.$selection;
                        final Function1<Set<String>, Unit> function1 = this.$onSelection;
                        final List<ChatShareCell> list = this.$cells;
                        this.L$0 = autoScroll;
                        this.label = 2;
                        $result4 = DragGestureDetectorKt.drag-jO51t88(awaitPointerEventScope, j, new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$ChatShareDragStrip$1$1$1$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj) {
                                return ChatShareSelectionScreenKt$ChatShareDragStrip$1$1.AnonymousClass1.invokeSuspend$lambda$3(fingerY, lazyListState3, current, start, z4, base, function0, function1, list, (PointerInputChange) obj);
                            }
                        }, (Continuation) this);
                        if ($result4 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        ((Boolean) $result4).booleanValue();
                        if (autoScroll != null) {
                            Job.DefaultImpls.cancel$default(autoScroll, (CancellationException) null, 1, (Object) null);
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                        autoScroll2 = autoScroll;
                        if (autoScroll2 != null) {
                            Job.DefaultImpls.cancel$default(autoScroll2, (CancellationException) null, 1, (Object) null);
                        }
                        throw th;
                    }
                case VoiceCorrectionDb.SCHEMA_VERSION /* 1 */:
                    $result3 = $result;
                    AwaitPointerEventScope $this$awaitEachGesture3 = (AwaitPointerEventScope) this.L$0;
                    ResultKt.throwOnFailure($result3);
                    $this$awaitEachGesture = $this$awaitEachGesture3;
                    $result2 = $result3;
                    down = (PointerInputChange) $result3;
                    LazyListState lazyListState4 = this.$listState;
                    long arg0$iv3 = down.getPosition-F1C5BW0();
                    int bits$iv$iv$iv3 = (int) (arg0$iv3 & 4294967295L);
                    numInvoke$indexAt = ChatShareSelectionScreenKt$ChatShareDragStrip$1$1.invoke$indexAt(lazyListState4, Float.intBitsToFloat(bits$iv$iv$iv3));
                    if (numInvoke$indexAt != null) {
                        return Unit.INSTANCE;
                    }
                    start = numInvoke$indexAt.intValue();
                    if (start >= 0) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        return Unit.INSTANCE;
                    }
                    final Set base2 = (Set) this.$selection.invoke();
                    on = !base2.contains(this.$cells.get(start).getId());
                    final Ref.IntRef current2 = new Ref.IntRef();
                    current2.element = start;
                    final Ref.FloatRef fingerY2 = new Ref.FloatRef();
                    long arg0$iv4 = down.getPosition-F1C5BW0();
                    int bits$iv$iv$iv4 = (int) (arg0$iv4 & 4294967295L);
                    fingerY2.element = Float.intBitsToFloat(bits$iv$iv$iv4);
                    if (on) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invokeSuspend$apply(start, current2, z2, base2, this.$selection, this.$onSelection, this.$cells);
                    CoroutineScope coroutineScope2 = this.$scope;
                    float f2 = this.$edge;
                    LazyListState lazyListState5 = this.$listState;
                    if (on) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    AwaitPointerEventScope awaitPointerEventScope2 = $this$awaitEachGesture;
                    autoScroll = BuildersKt.launch$default(coroutineScope2, (CoroutineContext) null, (CoroutineStart) null, new C00051($this$awaitEachGesture, fingerY2, f2, lazyListState5, current2, start, z3, base2, this.$selection, this.$onSelection, this.$cells, null), 3, (Object) null);
                    long j2 = down.getId-J3iCeTQ();
                    final LazyListState lazyListState6 = this.$listState;
                    if (on) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    final Function0 function2 = this.$selection;
                    final Function1 function3 = this.$onSelection;
                    final List list2 = this.$cells;
                    this.L$0 = autoScroll;
                    this.label = 2;
                    $result4 = DragGestureDetectorKt.drag-jO51t88(awaitPointerEventScope2, j2, new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$ChatShareDragStrip$1$1$1$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return ChatShareSelectionScreenKt$ChatShareDragStrip$1$1.AnonymousClass1.invokeSuspend$lambda$3(fingerY2, lazyListState6, current2, start, z4, base2, function2, function3, list2, (PointerInputChange) obj);
                        }
                    }, (Continuation) this);
                    if ($result4 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ((Boolean) $result4).booleanValue();
                    if (autoScroll != null) {
                        Job.DefaultImpls.cancel$default(autoScroll, (CancellationException) null, 1, (Object) null);
                    }
                    return Unit.INSTANCE;
                case 2:
                    $result4 = $result;
                    autoScroll2 = (Job) this.L$0;
                    try {
                        ResultKt.throwOnFailure($result4);
                        autoScroll = autoScroll2;
                        $result2 = $result4;
                        ((Boolean) $result4).booleanValue();
                        if (autoScroll != null) {
                            Job.DefaultImpls.cancel$default(autoScroll, (CancellationException) null, 1, (Object) null);
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th3) {
                        th = th3;
                        if (autoScroll2 != null) {
                            Job.DefaultImpls.cancel$default(autoScroll2, (CancellationException) null, 1, (Object) null);
                        }
                        throw th;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$apply(int start, Ref.IntRef current, boolean on, Set<String> set, Function0<? extends Set<String>> function0, Function1<? super Set<String>, Unit> function1, List<ChatShareCell> list) {
            int lo = Math.min(start, current.element);
            int hi = Math.max(start, current.element);
            Iterable $this$filter$iv = new IntRange(lo, hi);
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                int it = ((Number) element$iv$iv).intValue();
                if (it >= 0 && it < list.size()) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable $this$map$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                destination$iv$iv2.add(list.get(((Number) item$iv$iv).intValue()).getId());
            }
            List ids = (List) destination$iv$iv2;
            List list2 = ids;
            Set next = on ? SetsKt.plus(set, list2) : SetsKt.minus(set, CollectionsKt.toSet(list2));
            if (Intrinsics.areEqual(next, function0.invoke())) {
                return;
            }
            function1.invoke(next);
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$ChatShareDragStrip$1$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ChatShareSelectionScreen.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$ChatShareDragStrip$1$1$1$1", f = "ChatShareSelectionScreen.kt", i = {}, l = {483, 491}, m = "invokeSuspend", n = {}, s = {})
        static final class C00051 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ AwaitPointerEventScope $$this$awaitEachGesture;
            final /* synthetic */ Set<String> $base;
            final /* synthetic */ List<ChatShareCell> $cells;
            final /* synthetic */ Ref.IntRef $current;
            final /* synthetic */ float $edge;
            final /* synthetic */ Ref.FloatRef $fingerY;
            final /* synthetic */ LazyListState $listState;
            final /* synthetic */ boolean $on;
            final /* synthetic */ Function1<Set<String>, Unit> $onSelection;
            final /* synthetic */ Function0<Set<String>> $selection;
            final /* synthetic */ int $start;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C00051(AwaitPointerEventScope awaitPointerEventScope, Ref.FloatRef floatRef, float f, LazyListState lazyListState, Ref.IntRef intRef, int i, boolean z, Set<String> set, Function0<? extends Set<String>> function0, Function1<? super Set<String>, Unit> function1, List<ChatShareCell> list, Continuation<? super C00051> continuation) {
                super(2, continuation);
                this.$$this$awaitEachGesture = awaitPointerEventScope;
                this.$fingerY = floatRef;
                this.$edge = f;
                this.$listState = lazyListState;
                this.$current = intRef;
                this.$start = i;
                this.$on = z;
                this.$base = set;
                this.$selection = function0;
                this.$onSelection = function1;
                this.$cells = list;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00051(this.$$this$awaitEachGesture, this.$fingerY, this.$edge, this.$listState, this.$current, this.$start, this.$on, this.$base, this.$selection, this.$onSelection, this.$cells, continuation);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x0032 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:14:0x0053  */
            /* JADX WARN: Code duplicated, block: B:15:0x0056  */
            /* JADX WARN: Code duplicated, block: B:17:0x0060  */
            /* JADX WARN: Code duplicated, block: B:18:0x0063  */
            /* JADX WARN: Code duplicated, block: B:21:0x0069  */
            /* JADX WARN: Code duplicated, block: B:22:0x006b  */
            /* JADX WARN: Code duplicated, block: B:24:0x006e  */
            /* JADX WARN: Code duplicated, block: B:26:0x007e A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:29:0x008b  */
            /* JADX WARN: Code duplicated, block: B:31:0x00a4  */
            /* JADX WARN: Code duplicated, block: B:33:0x00a8  */
            /* JADX WARN: Code duplicated, block: B:34:0x00aa  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007c -> B:27:0x007f). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:21:0x0069
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                /*
                    r14 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r14.label
                    r2 = 0
                    r3 = 1
                    switch(r1) {
                        case 0: goto L1e;
                        case 1: goto L19;
                        case 2: goto L13;
                        default: goto Lb;
                    }
                Lb:
                    java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r15.<init>(r0)
                    throw r15
                L13:
                    kotlin.ResultKt.throwOnFailure(r15)
                    r1 = r14
                    goto L7f
                L19:
                    kotlin.ResultKt.throwOnFailure(r15)
                    r1 = r14
                    goto L33
                L1e:
                    kotlin.ResultKt.throwOnFailure(r15)
                    r1 = r14
                L22:
                    com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$ChatShareDragStrip$1$1$1$1$$ExternalSyntheticLambda0 r4 = new com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$ChatShareDragStrip$1$1$1$1$$ExternalSyntheticLambda0
                    r4.<init>()
                    r5 = r1
                    kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                    r1.label = r3
                    java.lang.Object r4 = androidx.compose.runtime.MonotonicFrameClockKt.withFrameNanos(r4, r5)
                    if (r4 != r0) goto L33
                    return r0
                L33:
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r4 = r1.$$this$awaitEachGesture
                    long r4 = r4.getSize-YbymL2g()
                    r6 = 0
                    r7 = r4
                    r9 = 0
                    r10 = 4294967295(0xffffffff, double:2.1219957905E-314)
                    long r10 = r10 & r7
                    int r7 = (int) r10
                    float r4 = (float) r7
                    kotlin.jvm.internal.Ref$FloatRef r5 = r1.$fingerY
                    float r5 = r5.element
                    float r6 = r1.$edge
                    float r6 = r4 - r6
                    int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
                    r6 = 0
                    if (r5 <= 0) goto L56
                    r5 = 1096810496(0x41600000, float:14.0)
                    goto L64
                L56:
                    kotlin.jvm.internal.Ref$FloatRef r4 = r1.$fingerY
                    float r4 = r4.element
                    float r5 = r1.$edge
                    int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
                    if (r4 >= 0) goto L63
                    r5 = -1050673152(0xffffffffc1600000, float:-14.0)
                    goto L64
                L63:
                    r5 = r6
                L64:
                    r4 = r5
                    int r5 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                    if (r5 != 0) goto L6b
                    r5 = r3
                    goto L6c
                L6b:
                    r5 = r2
                L6c:
                    if (r5 != 0) goto L22
                    androidx.compose.foundation.lazy.LazyListState r5 = r1.$listState
                    androidx.compose.foundation.gestures.ScrollableState r5 = (androidx.compose.foundation.gestures.ScrollableState) r5
                    r6 = r1
                    kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                    r7 = 2
                    r1.label = r7
                    java.lang.Object r4 = androidx.compose.foundation.gestures.ScrollExtensionsKt.scrollBy(r5, r4, r6)
                    if (r4 != r0) goto L7f
                    return r0
                L7f:
                    androidx.compose.foundation.lazy.LazyListState r4 = r1.$listState
                    kotlin.jvm.internal.Ref$FloatRef r5 = r1.$fingerY
                    float r5 = r5.element
                    java.lang.Integer r4 = com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$ChatShareDragStrip$1$1.access$invoke$indexAt(r4, r5)
                    if (r4 == 0) goto L22
                    kotlin.jvm.internal.Ref$IntRef r6 = r1.$current
                    int r5 = r1.$start
                    boolean r7 = r1.$on
                    java.util.Set<java.lang.String> r8 = r1.$base
                    kotlin.jvm.functions.Function0<java.util.Set<java.lang.String>> r9 = r1.$selection
                    kotlin.jvm.functions.Function1<java.util.Set<java.lang.String>, kotlin.Unit> r10 = r1.$onSelection
                    java.util.List<com.openminis.app.ui.chat.share.ChatShareCell> r11 = r1.$cells
                    java.lang.Number r4 = (java.lang.Number) r4
                    int r4 = r4.intValue()
                    r12 = 0
                    int r13 = r6.element
                    if (r4 == r13) goto L22
                    r6.element = r4
                    if (r7 == 0) goto Laa
                    r7 = r3
                    goto Lab
                Laa:
                    r7 = r2
                Lab:
                    com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$ChatShareDragStrip$1$1.AnonymousClass1.access$invokeSuspend$apply(r5, r6, r7, r8, r9, r10, r11)
                    goto L22
                */
                throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$ChatShareDragStrip$1$1.AnonymousClass1.C00051.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0(long it) {
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$3(Ref.FloatRef $fingerY, LazyListState $listState, Ref.IntRef $current, int $start, boolean $on, Set $base, Function0 $selection, Function1 $onSelection, List $cells, PointerInputChange change) {
            int it;
            long arg0$iv = change.getPosition-F1C5BW0();
            int bits$iv$iv$iv = (int) (4294967295L & arg0$iv);
            $fingerY.element = Float.intBitsToFloat(bits$iv$iv$iv);
            Integer numInvoke$indexAt = ChatShareSelectionScreenKt$ChatShareDragStrip$1$1.invoke$indexAt($listState, $fingerY.element);
            if (numInvoke$indexAt != null && (it = numInvoke$indexAt.intValue()) != $current.element) {
                $current.element = it;
                invokeSuspend$apply($start, $current, $on, $base, $selection, $onSelection, $cells);
            }
            change.consume();
            return Unit.INSTANCE;
        }
    }

    public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> continuation) {
        Object objAwaitEachGesture = ForEachGestureKt.awaitEachGesture($this$pointerInput, new AnonymousClass1(this.$cells, this.$selection, this.$scope, this.$listState, this.$onSelection, this.$edge, null), continuation);
        return objAwaitEachGesture == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : Unit.INSTANCE;
    }
}
