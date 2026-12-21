package com.openminis.app.ui.chat;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import com.mibot.cap.phone.setup.RootControl;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: ToggleAnchor.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001d0#R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R/\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00078B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006$"}, d2 = {"Lcom/openminis/app/ui/chat/TopAnchoredResize;", "", "durationMs", "", "<init>", "(J)V", "natural", "", "<set-?>", "shown", "getShown", "()Ljava/lang/Integer;", "setShown", "(Ljava/lang/Integer;)V", "shown$delegate", "Landroidx/compose/runtime/MutableState;", "job", "Lkotlinx/coroutines/Job;", "coords", "Landroidx/compose/ui/layout/LayoutCoordinates;", "getCoords", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "setCoords", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "modifier", "Landroidx/compose/ui/Modifier;", "getModifier", "()Landroidx/compose/ui/Modifier;", "toggle", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "anchor", "Lcom/openminis/app/ui/chat/ChatToggleAnchor;", "flip", "Lkotlin/Function0;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TopAnchoredResize {
    public static final int $stable = 8;
    private LayoutCoordinates coords;
    private final long durationMs;
    private Job job;
    private final Modifier modifier;
    private int natural;

    /* JADX INFO: renamed from: shown$delegate, reason: from kotlin metadata */
    private final MutableState shown;

    public TopAnchoredResize() {
        this(0L, 1, null);
    }

    public TopAnchoredResize(long durationMs) {
        this.durationMs = durationMs;
        this.natural = -1;
        this.shown = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.modifier = LayoutModifierKt.layout(ClipKt.clipToBounds(Modifier.INSTANCE), new Function3() { // from class: com.openminis.app.ui.chat.TopAnchoredResize$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return TopAnchoredResize.modifier$lambda$1(this.f$0, (MeasureScope) obj, (Measurable) obj2, (Constraints) obj3);
            }
        });
    }

    public /* synthetic */ TopAnchoredResize(long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 260L : j);
    }

    private final Integer getShown() {
        State $this$getValue$iv = this.shown;
        return (Integer) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setShown(Integer num) {
        MutableState $this$setValue$iv = this.shown;
        $this$setValue$iv.setValue(num);
    }

    public final LayoutCoordinates getCoords() {
        return this.coords;
    }

    public final void setCoords(LayoutCoordinates layoutCoordinates) {
        this.coords = layoutCoordinates;
    }

    public final Modifier getModifier() {
        return this.modifier;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeasureResult modifier$lambda$1(TopAnchoredResize this$0, MeasureScope layout, Measurable measurable, Constraints constraints) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        final Placeable p = measurable.mo6621measureBRTryo0(constraints.getValue());
        this$0.natural = p.getHeight();
        Integer shown = this$0.getShown();
        int h = shown != null ? shown.intValue() : p.getHeight();
        return MeasureScope.layout$default(layout, p.getWidth(), h, null, new Function1() { // from class: com.openminis.app.ui.chat.TopAnchoredResize$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TopAnchoredResize.modifier$lambda$1$lambda$0(p, (Placeable.PlacementScope) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit modifier$lambda$1$lambda$0(Placeable $p, Placeable.PlacementScope layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Placeable.PlacementScope.place$default(layout, $p, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    public final void toggle(CoroutineScope scope, ChatToggleAnchor anchor, Function0<Unit> flip) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(flip, "flip");
        Integer shown = getShown();
        int from = shown != null ? shown.intValue() : this.natural;
        Job job = this.job;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        if (from < 0) {
            flip.invoke();
            return;
        }
        setShown(Integer.valueOf(from));
        if (anchor != null) {
            anchor.markBusy(this.durationMs + ((long) 450));
        }
        flip.invoke();
        this.job = BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass1(from, anchor, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.TopAnchoredResize$toggle$1, reason: invalid class name */
    /* JADX INFO: compiled from: ToggleAnchor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.TopAnchoredResize$toggle$1", f = "ToggleAnchor.kt", i = {2, 2, 3, 3, 3}, l = {206, 207, 210, 212, 225, 226}, m = "invokeSuspend", n = {"current", "to", "current", "to", RootControl.KEY_START}, s = {"L$0", "I$0", "L$0", "I$0", "J$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ChatToggleAnchor $anchor;
        final /* synthetic */ int $from;
        int I$0;
        long J$0;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(int i, ChatToggleAnchor chatToggleAnchor, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$from = i;
            this.$anchor = chatToggleAnchor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TopAnchoredResize.this.new AnonymousClass1(this.$from, this.$anchor, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x00d6 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:26:0x00d7  */
        /* JADX WARN: Code duplicated, block: B:29:0x00e4  */
        /* JADX WARN: Code duplicated, block: B:31:0x00ee  */
        /* JADX WARN: Code duplicated, block: B:33:0x0101 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:36:0x0106  */
        /* JADX WARN: Code duplicated, block: B:38:0x0118 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:39:0x0119  */
        /* JADX WARN: Code duplicated, block: B:43:0x011e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00d7 -> B:27:0x00dc). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instruction units count: 308
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.TopAnchoredResize.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(long it) {
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(long it) {
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final long invokeSuspend$lambda$2(long it) {
            return it;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$3(long $start, TopAnchoredResize this$0, int $to, int $from, ChatToggleAnchor $anchor, Ref.IntRef $current, long now) {
            float t = ((now - $start) / 1000000.0f) / this$0.durationMs;
            int h = t >= 1.0f ? $to : ToggleAnchorMath.INSTANCE.heightAt($from, $to, t);
            if ($anchor != null) {
                $anchor.keepTop($current.element, h);
            }
            $current.element = h;
            this$0.setShown(Integer.valueOf(h));
            return t >= 1.0f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$4(long it) {
            return Unit.INSTANCE;
        }
    }
}
