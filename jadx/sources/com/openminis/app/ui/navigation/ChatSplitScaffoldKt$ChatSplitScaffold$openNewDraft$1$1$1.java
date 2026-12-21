package com.openminis.app.ui.navigation;

import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffoldRole;
import androidx.compose.material3.adaptive.navigation.ThreePaneScaffoldNavigator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatSplitScaffold.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffold$openNewDraft$1$1$1", f = "ChatSplitScaffold.kt", i = {}, l = {457}, m = "invokeSuspend", n = {}, s = {})
final class ChatSplitScaffoldKt$ChatSplitScaffold$openNewDraft$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $draft;
    final /* synthetic */ ThreePaneScaffoldNavigator<String> $navigator;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatSplitScaffoldKt$ChatSplitScaffold$openNewDraft$1$1$1(ThreePaneScaffoldNavigator<String> threePaneScaffoldNavigator, String str, Continuation<? super ChatSplitScaffoldKt$ChatSplitScaffold$openNewDraft$1$1$1> continuation) {
        super(2, continuation);
        this.$navigator = threePaneScaffoldNavigator;
        this.$draft = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatSplitScaffoldKt$ChatSplitScaffold$openNewDraft$1$1$1(this.$navigator, this.$draft, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatSplitScaffoldKt$ChatSplitScaffold$openNewDraft$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (this.$navigator.navigateTo(ListDetailPaneScaffoldRole.INSTANCE.getDetail(), this.$draft, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
