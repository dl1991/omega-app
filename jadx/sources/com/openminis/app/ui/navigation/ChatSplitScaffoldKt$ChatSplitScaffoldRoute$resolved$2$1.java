package com.openminis.app.ui.navigation;

import android.content.Context;
import androidx.compose.runtime.ProduceStateScope;
import com.openminis.app.ui.glass.GlassChatTarget;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ChatSplitScaffold.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffoldRoute$resolved$2$1", f = "ChatSplitScaffold.kt", i = {}, l = {926}, m = "invokeSuspend", n = {}, s = {})
final class ChatSplitScaffoldKt$ChatSplitScaffoldRoute$resolved$2$1 extends SuspendLambda implements Function2<ProduceStateScope<String>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $ctx;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatSplitScaffoldKt$ChatSplitScaffoldRoute$resolved$2$1(Context context, Continuation<? super ChatSplitScaffoldKt$ChatSplitScaffoldRoute$resolved$2$1> continuation) {
        super(2, continuation);
        this.$ctx = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChatSplitScaffoldKt$ChatSplitScaffoldRoute$resolved$2$1 chatSplitScaffoldKt$ChatSplitScaffoldRoute$resolved$2$1 = new ChatSplitScaffoldKt$ChatSplitScaffoldRoute$resolved$2$1(this.$ctx, continuation);
        chatSplitScaffoldKt$ChatSplitScaffoldRoute$resolved$2$1.L$0 = obj;
        return chatSplitScaffoldKt$ChatSplitScaffoldRoute$resolved$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<String> produceStateScope, Continuation<? super Unit> continuation) {
        return ((ChatSplitScaffoldKt$ChatSplitScaffoldRoute$resolved$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        ProduceStateScope $this$produceState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                $this$produceState = (ProduceStateScope) this.L$0;
                this.L$0 = $this$produceState;
                this.label = 1;
                Object objResolve = GlassChatTarget.INSTANCE.resolve(this.$ctx, this);
                if (objResolve == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objResolve;
                break;
            case 1:
                ProduceStateScope produceStateScope = (ProduceStateScope) this.L$0;
                ResultKt.throwOnFailure($result);
                $this$produceState = produceStateScope;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String str = (String) $result;
        if (str == null) {
            str = "\u0000list";
        }
        $this$produceState.setValue(str);
        return Unit.INSTANCE;
    }
}
