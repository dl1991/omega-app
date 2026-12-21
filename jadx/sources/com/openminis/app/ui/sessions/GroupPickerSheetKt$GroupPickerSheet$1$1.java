package com.openminis.app.ui.sessions;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: GroupPickerSheet.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.sessions.GroupPickerSheetKt$GroupPickerSheet$1$1", f = "GroupPickerSheet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class GroupPickerSheetKt$GroupPickerSheet$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SessionListViewModel.GroupSuggestion.Create $createSuggestion;
    final /* synthetic */ MutableState<String> $newDesc$delegate;
    final /* synthetic */ MutableState<String> $newName$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GroupPickerSheetKt$GroupPickerSheet$1$1(SessionListViewModel.GroupSuggestion.Create create, MutableState<String> mutableState, MutableState<String> mutableState2, Continuation<? super GroupPickerSheetKt$GroupPickerSheet$1$1> continuation) {
        super(2, continuation);
        this.$createSuggestion = create;
        this.$newName$delegate = mutableState;
        this.$newDesc$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupPickerSheetKt$GroupPickerSheet$1$1(this.$createSuggestion, this.$newName$delegate, this.$newDesc$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((GroupPickerSheetKt$GroupPickerSheet$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                if (this.$createSuggestion != null) {
                    GroupPickerSheetKt.GroupPickerSheet$lambda$3(this.$newName$delegate, this.$createSuggestion.getName());
                    String it = this.$createSuggestion.getDescription();
                    if (it != null) {
                        GroupPickerSheetKt.GroupPickerSheet$lambda$6(this.$newDesc$delegate, StringsKt.take(it, 100));
                    }
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
