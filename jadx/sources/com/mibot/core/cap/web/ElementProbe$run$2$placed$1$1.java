package com.mibot.core.cap.web;

import androidx.appcompat.app.AppCompatDelegate;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ElementProbe.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lcom/mibot/core/cap/web/ElementProbe$Placed;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.cap.web.ElementProbe$run$2$placed$1$1", f = "ElementProbe.kt", i = {0}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY}, m = "invokeSuspend", n = {"id"}, s = {"I$0"})
final class ElementProbe$run$2$placed$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Integer, ? extends ElementProbe.Placed>>, Object> {
    final /* synthetic */ Map<Integer, ElementProbe.Anchor> $anchors;
    final /* synthetic */ ElementFusion.Candidate $c;
    final /* synthetic */ ElementFusion.Input $withAx;
    int I$0;
    int label;
    final /* synthetic */ ElementProbe this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ElementProbe$run$2$placed$1$1(ElementFusion.Candidate candidate, ElementProbe elementProbe, Map<Integer, ElementProbe.Anchor> map, ElementFusion.Input input, Continuation<? super ElementProbe$run$2$placed$1$1> continuation) {
        super(2, continuation);
        this.$c = candidate;
        this.this$0 = elementProbe;
        this.$anchors = map;
        this.$withAx = input;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ElementProbe$run$2$placed$1$1(this.$c, this.this$0, this.$anchors, this.$withAx, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Integer, ? extends ElementProbe.Placed>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<Integer, ElementProbe.Placed>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<Integer, ElementProbe.Placed>> continuation) {
        return ((ElementProbe$run$2$placed$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        int id;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Pair pair = null;
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Integer backendId = this.$c.getNode().getBackendId();
                if (backendId != null) {
                    ElementProbe elementProbe = this.this$0;
                    Map<Integer, ElementProbe.Anchor> map = this.$anchors;
                    ElementFusion.Input input = this.$withAx;
                    ElementFusion.Candidate candidate = this.$c;
                    id = backendId.intValue();
                    ElementProbe.Anchor anchor = (ElementProbe.Anchor) MapsKt.getValue(map, Boxing.boxInt(id));
                    ElementFusion.Box boxClip = ElementFusion.INSTANCE.clip(input, candidate);
                    this.I$0 = id;
                    this.label = 1;
                    Object objPlace = elementProbe.place(anchor, boxClip, this);
                    if (objPlace == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objPlace;
                    ElementProbe.Placed it = (ElementProbe.Placed) $result;
                    pair = it != null ? TuplesKt.to(Boxing.boxInt(id), it) : null;
                }
                return pair;
            case 1:
                id = this.I$0;
                ResultKt.throwOnFailure($result);
                ElementProbe.Placed it2 = (ElementProbe.Placed) $result;
                if (it2 != null) {
                }
                return pair;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
