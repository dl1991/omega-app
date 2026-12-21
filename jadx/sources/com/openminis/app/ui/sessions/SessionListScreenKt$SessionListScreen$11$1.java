package com.openminis.app.ui.sessions;

import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.openminis.app.sandbox.ContainerDns;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SessionListScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = ContainerDns.RESOLVER_MAX_SERVERS, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListScreenKt$SessionListScreen$11$1", f = "SessionListScreen.kt", i = {0, 1}, l = {917, 918, 929}, m = "invokeSuspend", n = {"fid", "fid"}, s = {"L$0", "L$0"})
final class SessionListScreenKt$SessionListScreen$11$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Density $densityForAnchor;
    final /* synthetic */ Map<String, Integer> $folderHeaderIndices;
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ MutableState<String> $pendingExpandFolderId$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SessionListScreenKt$SessionListScreen$11$1(LazyListState lazyListState, Density density, Map<String, Integer> map, MutableState<String> mutableState, Continuation<? super SessionListScreenKt$SessionListScreen$11$1> continuation) {
        super(2, continuation);
        this.$listState = lazyListState;
        this.$densityForAnchor = density;
        this.$folderHeaderIndices = map;
        this.$pendingExpandFolderId$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SessionListScreenKt$SessionListScreen$11$1(this.$listState, this.$densityForAnchor, this.$folderHeaderIndices, this.$pendingExpandFolderId$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0088  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:46:0x009b A[SYNTHETIC] */
    public final Object invokeSuspend(Object $result) {
        String fid;
        String key;
        Iterator it;
        Object element$iv;
        LazyListItemInfo item;
        Integer num;
        LazyListState lazyListState;
        int it2;
        LazyListItemInfo it3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean offscreen = true;
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                fid = SessionListScreenKt.SessionListScreen$lambda$123(this.$pendingExpandFolderId$delegate);
                if (fid == null) {
                    return Unit.INSTANCE;
                }
                this.L$0 = fid;
                this.label = 1;
                if (MonotonicFrameClockKt.withFrameNanos(new Function1() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionListScreen$11$1$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return SessionListScreenKt$SessionListScreen$11$1.invokeSuspend$lambda$0(((Long) obj).longValue());
                    }
                }, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.L$0 = fid;
                this.label = 2;
                if (MonotonicFrameClockKt.withFrameNanos(new Function1() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionListScreen$11$1$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj) {
                        return SessionListScreenKt$SessionListScreen$11$1.invokeSuspend$lambda$1(((Long) obj).longValue());
                    }
                }, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                key = "folder_" + fid;
                LazyListLayoutInfo layout = this.$listState.getLayoutInfo();
                Iterable $this$firstOrNull$iv = layout.getVisibleItemsInfo();
                it = $this$firstOrNull$iv.iterator();
                do {
                    if (it.hasNext()) {
                        element$iv = it.next();
                        it3 = (LazyListItemInfo) element$iv;
                    } else {
                        element$iv = null;
                    }
                    item = (LazyListItemInfo) element$iv;
                    Density $this$invokeSuspend_u24lambda_u243 = this.$densityForAnchor;
                    int slack = (int) $this$invokeSuspend_u24lambda_u243.toPx-0680j_4(Dp.constructor-impl(8));
                    if (item != null && item.getOffset() >= layout.getViewportStartOffset() - slack && item.getOffset() + item.getSize() <= layout.getViewportEndOffset() + slack) {
                        offscreen = false;
                    }
                    if (offscreen && (num = this.$folderHeaderIndices.get(fid)) != null) {
                        lazyListState = this.$listState;
                        it2 = num.intValue();
                        this.L$0 = null;
                        this.label = 3;
                        if (LazyListState.animateScrollToItem$default(lazyListState, it2, 0, this, 2, (Object) null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    this.$pendingExpandFolderId$delegate.setValue(null);
                    return Unit.INSTANCE;
                } while (!Intrinsics.areEqual(it3.getKey(), key));
                item = (LazyListItemInfo) element$iv;
                Density $this$invokeSuspend_u24lambda_u244 = this.$densityForAnchor;
                int slack2 = (int) $this$invokeSuspend_u24lambda_u244.toPx-0680j_4(Dp.constructor-impl(8));
                if (item != null) {
                    offscreen = false;
                }
                if (offscreen) {
                    lazyListState = this.$listState;
                    it2 = num.intValue();
                    this.L$0 = null;
                    this.label = 3;
                    if (LazyListState.animateScrollToItem$default(lazyListState, it2, 0, this, 2, (Object) null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                this.$pendingExpandFolderId$delegate.setValue(null);
                return Unit.INSTANCE;
            case 1:
                fid = (String) this.L$0;
                ResultKt.throwOnFailure($result);
                this.L$0 = fid;
                this.label = 2;
                if (MonotonicFrameClockKt.withFrameNanos(new Function1() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionListScreen$11$1$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj) {
                        return SessionListScreenKt$SessionListScreen$11$1.invokeSuspend$lambda$1(((Long) obj).longValue());
                    }
                }, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                key = "folder_" + fid;
                LazyListLayoutInfo layout2 = this.$listState.getLayoutInfo();
                Iterable $this$firstOrNull$iv2 = layout2.getVisibleItemsInfo();
                it = $this$firstOrNull$iv2.iterator();
                do {
                    if (it.hasNext()) {
                        element$iv = it.next();
                        it3 = (LazyListItemInfo) element$iv;
                    } else {
                        element$iv = null;
                    }
                    item = (LazyListItemInfo) element$iv;
                    Density $this$invokeSuspend_u24lambda_u245 = this.$densityForAnchor;
                    int slack3 = (int) $this$invokeSuspend_u24lambda_u245.toPx-0680j_4(Dp.constructor-impl(8));
                    if (item != null) {
                        offscreen = false;
                    }
                    if (offscreen) {
                        lazyListState = this.$listState;
                        it2 = num.intValue();
                        this.L$0 = null;
                        this.label = 3;
                        if (LazyListState.animateScrollToItem$default(lazyListState, it2, 0, this, 2, (Object) null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    this.$pendingExpandFolderId$delegate.setValue(null);
                    return Unit.INSTANCE;
                } while (!Intrinsics.areEqual(it3.getKey(), key));
                item = (LazyListItemInfo) element$iv;
                Density $this$invokeSuspend_u24lambda_u246 = this.$densityForAnchor;
                int slack4 = (int) $this$invokeSuspend_u24lambda_u246.toPx-0680j_4(Dp.constructor-impl(8));
                if (item != null) {
                    offscreen = false;
                }
                if (offscreen) {
                    lazyListState = this.$listState;
                    it2 = num.intValue();
                    this.L$0 = null;
                    this.label = 3;
                    if (LazyListState.animateScrollToItem$default(lazyListState, it2, 0, this, 2, (Object) null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                this.$pendingExpandFolderId$delegate.setValue(null);
                return Unit.INSTANCE;
            case 2:
                fid = (String) this.L$0;
                ResultKt.throwOnFailure($result);
                key = "folder_" + fid;
                LazyListLayoutInfo layout3 = this.$listState.getLayoutInfo();
                Iterable $this$firstOrNull$iv3 = layout3.getVisibleItemsInfo();
                it = $this$firstOrNull$iv3.iterator();
                do {
                    if (it.hasNext()) {
                        element$iv = it.next();
                        it3 = (LazyListItemInfo) element$iv;
                    } else {
                        element$iv = null;
                    }
                    item = (LazyListItemInfo) element$iv;
                    Density $this$invokeSuspend_u24lambda_u247 = this.$densityForAnchor;
                    int slack5 = (int) $this$invokeSuspend_u24lambda_u247.toPx-0680j_4(Dp.constructor-impl(8));
                    if (item != null) {
                        offscreen = false;
                    }
                    if (offscreen) {
                        lazyListState = this.$listState;
                        it2 = num.intValue();
                        this.L$0 = null;
                        this.label = 3;
                        if (LazyListState.animateScrollToItem$default(lazyListState, it2, 0, this, 2, (Object) null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    this.$pendingExpandFolderId$delegate.setValue(null);
                    return Unit.INSTANCE;
                } while (!Intrinsics.areEqual(it3.getKey(), key));
                item = (LazyListItemInfo) element$iv;
                Density $this$invokeSuspend_u24lambda_u248 = this.$densityForAnchor;
                int slack6 = (int) $this$invokeSuspend_u24lambda_u248.toPx-0680j_4(Dp.constructor-impl(8));
                if (item != null) {
                    offscreen = false;
                }
                if (offscreen) {
                    lazyListState = this.$listState;
                    it2 = num.intValue();
                    this.L$0 = null;
                    this.label = 3;
                    if (LazyListState.animateScrollToItem$default(lazyListState, it2, 0, this, 2, (Object) null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                this.$pendingExpandFolderId$delegate.setValue(null);
                return Unit.INSTANCE;
            case ContainerDns.RESOLVER_MAX_SERVERS /* 3 */:
                ResultKt.throwOnFailure($result);
                this.$pendingExpandFolderId$delegate.setValue(null);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(long it) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(long it) {
        return Unit.INSTANCE;
    }
}
