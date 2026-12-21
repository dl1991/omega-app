package com.openminis.app.ui.chat;

import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$scrollToPreviousUserTurn$1$1", f = "ChatScreen.kt", i = {SendReturnMode.PREF_SEND, SendReturnMode.PREF_SEND, SendReturnMode.PREF_SEND, SendReturnMode.PREF_SEND, SendReturnMode.PREF_SEND, SendReturnMode.PREF_SEND, SendReturnMode.PREF_SEND, SendReturnMode.PREF_SEND, 3, 3, 3}, l = {1567, 1797, 1811, 1846, 1856}, m = "invokeSuspend", n = {"target", "targetKey", "targetIndex", "guard", "restoreIndex", "restoreOffset", "maxIdx", "probe", "targetKey", "landIndex", "vpH"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3", "L$0", "I$0", "I$1"})
final class ChatScreenKt$ChatScreen$scrollToPreviousUserTurn$1$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Map<String, Integer>> $flatRowIndexByKey;
    final /* synthetic */ MutableState<String> $lastJumpedUserId$delegate;
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ State<List<ChatMessage>> $messages$delegate;
    final /* synthetic */ Function4<String, Integer, Integer, Continuation<? super Unit>, Object> $tracedScrollToItem;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChatScreenKt$ChatScreen$scrollToPreviousUserTurn$1$1(LazyListState lazyListState, Function4<? super String, ? super Integer, ? super Integer, ? super Continuation<? super Unit>, ? extends Object> function4, MutableState<Map<String, Integer>> mutableState, State<? extends List<ChatMessage>> state, MutableState<String> mutableState2, Continuation<? super ChatScreenKt$ChatScreen$scrollToPreviousUserTurn$1$1> continuation) {
        super(1, continuation);
        this.$listState = lazyListState;
        this.$tracedScrollToItem = function4;
        this.$flatRowIndexByKey = mutableState;
        this.$messages$delegate = state;
        this.$lastJumpedUserId$delegate = mutableState2;
    }

    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$scrollToPreviousUserTurn$1$1(this.$listState, this.$tracedScrollToItem, this.$flatRowIndexByKey, this.$messages$delegate, this.$lastJumpedUserId$delegate, continuation);
    }

    public final Object invoke(Continuation<? super Unit> continuation) {
        return create(continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0241  */
    /* JADX WARN: Code duplicated, block: B:137:0x033b A[LOOP:7: B:122:0x02e8->B:137:0x033b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:156:0x0398  */
    /* JADX WARN: Code duplicated, block: B:174:0x04f8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:177:0x0504  */
    /* JADX WARN: Code duplicated, block: B:179:0x052a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:180:0x052b  */
    /* JADX WARN: Code duplicated, block: B:183:0x0559  */
    /* JADX WARN: Code duplicated, block: B:184:0x055b  */
    /* JADX WARN: Code duplicated, block: B:187:0x0566  */
    /* JADX WARN: Code duplicated, block: B:190:0x057e  */
    /* JADX WARN: Code duplicated, block: B:195:0x058b  */
    /* JADX WARN: Code duplicated, block: B:196:0x0594  */
    /* JADX WARN: Code duplicated, block: B:198:0x0597  */
    /* JADX WARN: Code duplicated, block: B:253:0x0345 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x01ed  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:180:0x052b -> B:181:0x0539). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r34) {
        /*
            Method dump skipped, instruction units count: 1850
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$scrollToPreviousUserTurn$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$9(int $viewportTop, int $viewportBottom, LazyListItemInfo item) {
        Object key = item.getKey();
        String k = key instanceof String ? (String) key : null;
        return k != null && StringsKt.startsWith$default(k, "user:", false, 2, (Object) null) && item.getOffset() >= $viewportTop && item.getOffset() + item.getSize() <= $viewportBottom;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String invokeSuspend$lambda$11(LazyListItemInfo it) {
        String id;
        Object key = it.getKey();
        String str = key instanceof String ? (String) key : null;
        if (str == null || (id = StringsKt.removePrefix(str, "user:")) == null) {
            return null;
        }
        if (id.length() > 0) {
            return id;
        }
        return null;
    }

    private static final Integer invokeSuspend$indexOfTargetKey(LazyListState listState, String targetKey) {
        Object element$iv;
        LazyListItemInfo it;
        Iterable $this$firstOrNull$iv = listState.getLayoutInfo().getVisibleItemsInfo();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (LazyListItemInfo) element$iv;
        } while (!Intrinsics.areEqual(it.getKey(), targetKey));
        LazyListItemInfo lazyListItemInfo = (LazyListItemInfo) element$iv;
        if (lazyListItemInfo != null) {
            return Integer.valueOf(lazyListItemInfo.getIndex());
        }
        return null;
    }
}
