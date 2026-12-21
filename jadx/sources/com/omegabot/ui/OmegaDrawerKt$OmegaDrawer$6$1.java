package com.omegabot.ui;

import androidx.compose.runtime.State;
import com.openminis.app.data.db.ChatSessionEntity;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OmegaDrawer.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.ui.OmegaDrawerKt$OmegaDrawer$6$1", f = "OmegaDrawer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class OmegaDrawerKt$OmegaDrawer$6$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<List<ChatSessionEntity>> $all$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    OmegaDrawerKt$OmegaDrawer$6$1(State<? extends List<ChatSessionEntity>> state, Continuation<? super OmegaDrawerKt$OmegaDrawer$6$1> continuation) {
        super(2, continuation);
        this.$all$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OmegaDrawerKt$OmegaDrawer$6$1(this.$all$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OmegaDrawerKt$OmegaDrawer$6$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                OmegaSessionTitles omegaSessionTitles = OmegaSessionTitles.INSTANCE;
                Iterable $this$associate$iv = OmegaDrawerKt.OmegaDrawer_EputwDU$lambda$9(this.$all$delegate);
                int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
                Map destination$iv$iv = new LinkedHashMap(capacity$iv);
                for (Object element$iv$iv : $this$associate$iv) {
                    ChatSessionEntity it = (ChatSessionEntity) element$iv$iv;
                    Pair pair = TuplesKt.to(it.getId(), OmegaDrawerKt.displayTitle(it));
                    destination$iv$iv.put(pair.getFirst(), pair.getSecond());
                }
                omegaSessionTitles.update(destination$iv$iv);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
