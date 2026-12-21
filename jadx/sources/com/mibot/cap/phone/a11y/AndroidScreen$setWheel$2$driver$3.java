package com.mibot.cap.phone.a11y;

import com.mibot.core.uistate.VisibleTextLine;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: AndroidScreen.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/mibot/core/uistate/VisibleTextLine;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$setWheel$2$driver$3", f = "AndroidScreen.kt", i = {}, l = {1384}, m = "invokeSuspend", n = {}, s = {})
final class AndroidScreen$setWheel$2$driver$3 extends SuspendLambda implements Function1<Continuation<? super List<? extends VisibleTextLine>>, Object> {
    int label;
    final /* synthetic */ AndroidScreen this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidScreen$setWheel$2$driver$3(AndroidScreen androidScreen, Continuation<? super AndroidScreen$setWheel$2$driver$3> continuation) {
        super(1, continuation);
        this.this$0 = androidScreen;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AndroidScreen$setWheel$2$driver$3(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends VisibleTextLine>> continuation) {
        return invoke2((Continuation<? super List<VisibleTextLine>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super List<VisibleTextLine>> continuation) {
        return ((AndroidScreen$setWheel$2$driver$3) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object visibleText = this.this$0.readVisibleText(this);
                return visibleText == coroutine_suspended ? coroutine_suspended : visibleText;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
