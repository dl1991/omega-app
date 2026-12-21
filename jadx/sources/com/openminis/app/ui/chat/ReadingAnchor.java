package com.openminis.app.ui.chat;

import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ReadingAnchor.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001 B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0018\u001a\u00020\nH\u0002J\n\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/openminis/app/ui/chat/ReadingAnchor;", "", "listState", "Landroidx/compose/foundation/lazy/LazyListState;", "toggleAnchor", "Lcom/openminis/app/ui/chat/ChatToggleAnchor;", "<init>", "(Landroidx/compose/foundation/lazy/LazyListState;Lcom/openminis/app/ui/chat/ChatToggleAnchor;)V", "readerAway", "Lkotlin/Function0;", "", "getReaderAway", "()Lkotlin/jvm/functions/Function0;", "setReaderAway", "(Lkotlin/jvm/functions/Function0;)V", "keepOnResize", "getKeepOnResize", "setKeepOnResize", "scope", "Lkotlinx/coroutines/CoroutineScope;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "setScope", "(Lkotlinx/coroutines/CoroutineScope;)V", "away", "anchorKey", "lastViewportHeight", "", "viewportModifier", "Landroidx/compose/ui/Modifier;", "getViewportModifier", "()Landroidx/compose/ui/Modifier;", "RowHold", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReadingAnchor {
    public static final int $stable = 8;
    private Function0<Boolean> keepOnResize;
    private int lastViewportHeight;
    private final LazyListState listState;
    private Function0<Boolean> readerAway;
    private CoroutineScope scope;
    private final ChatToggleAnchor toggleAnchor;
    private final Modifier viewportModifier;

    public ReadingAnchor(LazyListState listState, ChatToggleAnchor toggleAnchor) {
        Intrinsics.checkNotNullParameter(listState, "listState");
        Intrinsics.checkNotNullParameter(toggleAnchor, "toggleAnchor");
        this.listState = listState;
        this.toggleAnchor = toggleAnchor;
        this.readerAway = new Function0() { // from class: com.openminis.app.ui.chat.ReadingAnchor$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ReadingAnchor.readerAway$lambda$0());
            }
        };
        this.keepOnResize = new Function0() { // from class: com.openminis.app.ui.chat.ReadingAnchor$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ReadingAnchor.keepOnResize$lambda$1());
            }
        };
        this.lastViewportHeight = -1;
        this.viewportModifier = LayoutModifierKt.layout(Modifier.INSTANCE, new Function3() { // from class: com.openminis.app.ui.chat.ReadingAnchor$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return ReadingAnchor.viewportModifier$lambda$7(this.f$0, (MeasureScope) obj, (Measurable) obj2, (Constraints) obj3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean readerAway$lambda$0() {
        return false;
    }

    public final Function0<Boolean> getReaderAway() {
        return this.readerAway;
    }

    public final void setReaderAway(Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.readerAway = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean keepOnResize$lambda$1() {
        return false;
    }

    public final Function0<Boolean> getKeepOnResize() {
        return this.keepOnResize;
    }

    public final void setKeepOnResize(Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.keepOnResize = function0;
    }

    public final CoroutineScope getScope() {
        return this.scope;
    }

    public final void setScope(CoroutineScope coroutineScope) {
        this.scope = coroutineScope;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean away() {
        Snapshot.Companion this_$iv = Snapshot.INSTANCE;
        Snapshot previousSnapshot$iv = this_$iv.getCurrentThreadSnapshot();
        Function1<Object, Unit> readObserver = previousSnapshot$iv != null ? previousSnapshot$iv.getReadObserver() : null;
        Snapshot newSnapshot$iv = this_$iv.makeCurrentNonObservable(previousSnapshot$iv);
        try {
            return (!this.readerAway.invoke().booleanValue() || this.listState.isScrollInProgress() || this.toggleAnchor.isBusy()) ? false : true;
        } finally {
            this_$iv.restoreNonObservable(previousSnapshot$iv, newSnapshot$iv, readObserver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object anchorKey() {
        Snapshot.Companion this_$iv = Snapshot.INSTANCE;
        Snapshot previousSnapshot$iv = this_$iv.getCurrentThreadSnapshot();
        Function1<Object, Unit> readObserver = previousSnapshot$iv != null ? previousSnapshot$iv.getReadObserver() : null;
        Snapshot newSnapshot$iv = this_$iv.makeCurrentNonObservable(previousSnapshot$iv);
        try {
            LazyListItemInfo lazyListItemInfo = (LazyListItemInfo) CollectionsKt.firstOrNull((List) this.listState.getLayoutInfo().getVisibleItemsInfo());
            return lazyListItemInfo != null ? lazyListItemInfo.getKey() : null;
        } finally {
            this_$iv.restoreNonObservable(previousSnapshot$iv, newSnapshot$iv, readObserver);
        }
    }

    public final Modifier getViewportModifier() {
        return this.viewportModifier;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeasureResult viewportModifier$lambda$7(ReadingAnchor this$0, MeasureScope layout, Measurable measurable, Constraints constraints) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        int height = Constraints.m7894getHasBoundedHeightimpl(constraints.getValue()) ? Constraints.m7898getMaxHeightimpl(constraints.getValue()) : -1;
        int old = this$0.lastViewportHeight;
        this$0.lastViewportHeight = height;
        Snapshot.Companion this_$iv = Snapshot.INSTANCE;
        Snapshot previousSnapshot$iv = this_$iv.getCurrentThreadSnapshot();
        Function1<Object, Unit> readObserver = previousSnapshot$iv != null ? previousSnapshot$iv.getReadObserver() : null;
        Snapshot newSnapshot$iv = this_$iv.makeCurrentNonObservable(previousSnapshot$iv);
        try {
            boolean z = this$0.keepOnResize.invoke().booleanValue() && !this$0.toggleAnchor.isBusy();
            this_$iv.restoreNonObservable(previousSnapshot$iv, newSnapshot$iv, readObserver);
            boolean keep = z;
            if (ReadingAnchorMath.INSTANCE.shouldKeepOnResize(old, height, keep)) {
                Snapshot.Companion this_$iv2 = Snapshot.INSTANCE;
                Snapshot previousSnapshot$iv2 = this_$iv2.getCurrentThreadSnapshot();
                Function1<Object, Unit> readObserver2 = previousSnapshot$iv2 != null ? previousSnapshot$iv2.getReadObserver() : null;
                Snapshot newSnapshot$iv2 = this_$iv2.makeCurrentNonObservable(previousSnapshot$iv2);
                try {
                    this$0.listState.requestScrollToItem(this$0.listState.getFirstVisibleItemIndex(), ReadingAnchorMath.INSTANCE.offsetAfterViewportResize(this$0.listState.getFirstVisibleItemScrollOffset(), old, height));
                    Unit unit = Unit.INSTANCE;
                } finally {
                    this_$iv2.restoreNonObservable(previousSnapshot$iv2, newSnapshot$iv2, readObserver2);
                }
            }
            final Placeable placeable = measurable.mo6621measureBRTryo0(constraints.getValue());
            return MeasureScope.layout$default(layout, placeable.getWidth(), placeable.getHeight(), null, new Function1() { // from class: com.openminis.app.ui.chat.ReadingAnchor$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReadingAnchor.viewportModifier$lambda$7$lambda$6(placeable, (Placeable.PlacementScope) obj);
                }
            }, 4, null);
        } catch (Throwable th) {
            this_$iv.restoreNonObservable(previousSnapshot$iv, newSnapshot$iv, readObserver);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit viewportModifier$lambda$7$lambda$6(Placeable $placeable, Placeable.PlacementScope layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Placeable.PlacementScope.place$default(layout, $placeable, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: ReadingAnchor.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/ui/chat/ReadingAnchor$RowHold;", "", "key", "<init>", "(Lcom/openminis/app/ui/chat/ReadingAnchor;Ljava/lang/Object;)V", "reported", "", "natural", "pending", "", "release", "Landroidx/compose/runtime/MutableIntState;", "modifier", "Landroidx/compose/ui/Modifier;", "getModifier", "()Landroidx/compose/ui/Modifier;", "hold", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class RowHold {
        private final Object key;
        private final Modifier modifier;
        private int natural;
        private boolean pending;
        private final MutableIntState release;
        private int reported;
        final /* synthetic */ ReadingAnchor this$0;

        public RowHold(ReadingAnchor this$0, Object key) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.this$0 = this$0;
            this.key = key;
            this.reported = -1;
            this.natural = -1;
            this.release = SnapshotIntStateKt.mutableIntStateOf(0);
            Modifier.Companion companion = Modifier.INSTANCE;
            final ReadingAnchor readingAnchor = this.this$0;
            this.modifier = LayoutModifierKt.layout(companion, new Function3() { // from class: com.openminis.app.ui.chat.ReadingAnchor$RowHold$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ReadingAnchor.RowHold.modifier$lambda$2(this.f$0, readingAnchor, (MeasureScope) obj, (Measurable) obj2, (Constraints) obj3);
                }
            });
        }

        public final Modifier getModifier() {
            return this.modifier;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final MeasureResult modifier$lambda$2(RowHold this$0, ReadingAnchor this$1, MeasureScope layout, Measurable measurable, Constraints constraints) {
            int height;
            Intrinsics.checkNotNullParameter(layout, "$this$layout");
            Intrinsics.checkNotNullParameter(measurable, "measurable");
            this$0.release.getIntValue();
            final Placeable placeable = measurable.mo6621measureBRTryo0(constraints.getValue());
            this$0.natural = placeable.getHeight();
            if (this$0.pending) {
                height = this$0.reported;
            } else if (ReadingAnchorMath.INSTANCE.shouldHoldGrowth(this$0.reported, this$0.natural, Intrinsics.areEqual(this$1.anchorKey(), this$0.key), this$1.away())) {
                this$0.hold();
                height = this$0.reported;
            } else {
                int it = this$0.natural;
                this$0.reported = it;
                height = it;
            }
            return MeasureScope.layout$default(layout, placeable.getWidth(), height, null, new Function1() { // from class: com.openminis.app.ui.chat.ReadingAnchor$RowHold$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReadingAnchor.RowHold.modifier$lambda$2$lambda$1(placeable, (Placeable.PlacementScope) obj);
                }
            }, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit modifier$lambda$2$lambda$1(Placeable $placeable, Placeable.PlacementScope layout) {
            Intrinsics.checkNotNullParameter(layout, "$this$layout");
            Placeable.PlacementScope.place$default(layout, $placeable, 0, 0, 0.0f, 4, null);
            return Unit.INSTANCE;
        }

        private final void hold() {
            CoroutineScope s = this.this$0.getScope();
            if (s == null) {
                return;
            }
            this.pending = true;
            BuildersKt__Builders_commonKt.launch$default(s, null, null, new ReadingAnchor$RowHold$hold$1(this, this.this$0, null), 3, null);
        }
    }
}
