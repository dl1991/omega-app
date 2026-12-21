package com.openminis.app.ui.navigation;

import android.content.SharedPreferences;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatSplitScaffold.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.navigation.ChatSplitScaffoldKt$ChatSplitScaffold$3$4$1", f = "ChatSplitScaffold.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatSplitScaffoldKt$ChatSplitScaffold$3$4$1 extends SuspendLambda implements Function3<CoroutineScope, Float, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Dp> $listPaneWidth$delegate;
    final /* synthetic */ SharedPreferences $uiPrefs;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatSplitScaffoldKt$ChatSplitScaffold$3$4$1(SharedPreferences sharedPreferences, MutableState<Dp> mutableState, Continuation<? super ChatSplitScaffoldKt$ChatSplitScaffold$3$4$1> continuation) {
        super(3, continuation);
        this.$uiPrefs = sharedPreferences;
        this.$listPaneWidth$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Float f, Continuation<? super Unit> continuation) {
        return invoke(coroutineScope, f.floatValue(), continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, float f, Continuation<? super Unit> continuation) {
        return new ChatSplitScaffoldKt$ChatSplitScaffold$3$4$1(this.$uiPrefs, this.$listPaneWidth$delegate, continuation).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                this.$uiPrefs.edit().putFloat("tablet_list_pane_width_dp", ChatSplitScaffoldKt.ChatSplitScaffold$lambda$3(this.$listPaneWidth$delegate)).apply();
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
