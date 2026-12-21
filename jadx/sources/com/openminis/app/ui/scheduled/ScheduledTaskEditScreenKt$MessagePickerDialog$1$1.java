package com.openminis.app.ui.scheduled;

import androidx.compose.runtime.MutableState;
import com.openminis.app.ui.terminal.emulator.TextAttributes;
import com.openminis.app.usage.UsageReportBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ScheduledTaskEditScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes26.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", UsageReportBuilder.UNKNOWN_MODEL, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, TextAttributes.BOLD, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$MessagePickerDialog$1$1", f = "ScheduledTaskEditScreen.kt", i = {}, l = {839}, m = "invokeSuspend", n = {}, s = {})
final class ScheduledTaskEditScreenKt$MessagePickerDialog$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<List<ScheduledTasksViewModel.MessageOption>> $messages$delegate;
    final /* synthetic */ String $sessionId;
    final /* synthetic */ ScheduledTasksViewModel $vm;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScheduledTaskEditScreenKt$MessagePickerDialog$1$1(ScheduledTasksViewModel scheduledTasksViewModel, String str, MutableState<List<ScheduledTasksViewModel.MessageOption>> mutableState, Continuation<? super ScheduledTaskEditScreenKt$MessagePickerDialog$1$1> continuation) {
        super(2, continuation);
        this.$vm = scheduledTasksViewModel;
        this.$sessionId = str;
        this.$messages$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ScheduledTaskEditScreenKt$MessagePickerDialog$1$1(this.$vm, this.$sessionId, this.$messages$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        MutableState<List<ScheduledTasksViewModel.MessageOption>> mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                mutableState = this.$messages$delegate;
                this.L$0 = mutableState;
                this.label = 1;
                Object objListUserMessages = this.$vm.listUserMessages(this.$sessionId, (Continuation) this);
                if (objListUserMessages == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objListUserMessages;
                break;
            case TextAttributes.BOLD /* 1 */:
                MutableState<List<ScheduledTasksViewModel.MessageOption>> mutableState2 = (MutableState) this.L$0;
                ResultKt.throwOnFailure($result);
                mutableState = mutableState2;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        mutableState.setValue((List) $result);
        return Unit.INSTANCE;
    }
}
