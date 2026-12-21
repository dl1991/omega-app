package com.openminis.app.ui.scheduled;

import androidx.compose.runtime.MutableState;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.scheduled.PrefilledToolCall;
import com.openminis.app.scheduled.ScheduledRepeatMode;
import com.openminis.app.scheduled.ScheduledTask;
import com.openminis.app.ui.terminal.emulator.TextAttributes;
import com.openminis.app.usage.UsageReportBuilder;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ScheduledTaskEditScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes26.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", UsageReportBuilder.UNKNOWN_MODEL, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, TextAttributes.BOLD, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$3$15$1$1", f = "ScheduledTaskEditScreen.kt", i = {}, l = {307}, m = "invokeSuspend", n = {}, s = {})
final class ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$3$15$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Long> $createdAt$delegate;
    final /* synthetic */ MutableState<Set<Integer>> $customDays$delegate;
    final /* synthetic */ MutableState<Boolean> $enabled$delegate;
    final /* synthetic */ MutableState<Long> $endDateMs$delegate;
    final /* synthetic */ MutableState<ScheduledTask> $fixedTriggerTask$delegate;
    final /* synthetic */ MutableState<Integer> $hour$delegate;
    final /* synthetic */ boolean $isNew;
    final /* synthetic */ MutableState<String> $label$delegate;
    final /* synthetic */ MutableState<Long> $lastFiredAt$delegate;
    final /* synthetic */ MutableState<String> $lastResultPreview$delegate;
    final /* synthetic */ MutableState<String> $lastResultSessionId$delegate;
    final /* synthetic */ MutableState<Integer> $minute$delegate;
    final /* synthetic */ MutableState<String> $modelBinding$delegate;
    final /* synthetic */ Function0<Unit> $onBack;
    final /* synthetic */ MutableState<PrefilledToolCall> $prefillToolCall$delegate;
    final /* synthetic */ MutableState<String> $prompt$delegate;
    final /* synthetic */ MutableState<ScheduledRepeatMode> $repeatMode$delegate;
    final /* synthetic */ MutableState<Long> $startDateMs$delegate;
    final /* synthetic */ MutableState<TargetKind> $targetKind$delegate;
    final /* synthetic */ MutableState<String> $targetMessageId$delegate;
    final /* synthetic */ MutableState<String> $targetSessionId$delegate;
    final /* synthetic */ String $taskId;
    final /* synthetic */ MutableState<ThinkingLevel> $thinkingLevel$delegate;
    final /* synthetic */ ScheduledTasksViewModel $vm;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$3$15$1$1(ScheduledTasksViewModel scheduledTasksViewModel, boolean z, Function0<Unit> function0, String str, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<Integer> mutableState3, MutableState<Integer> mutableState4, MutableState<ScheduledRepeatMode> mutableState5, MutableState<Set<Integer>> mutableState6, MutableState<Boolean> mutableState7, MutableState<Long> mutableState8, MutableState<Long> mutableState9, MutableState<String> mutableState10, MutableState<String> mutableState11, MutableState<TargetKind> mutableState12, MutableState<String> mutableState13, MutableState<String> mutableState14, MutableState<String> mutableState15, MutableState<ThinkingLevel> mutableState16, MutableState<PrefilledToolCall> mutableState17, MutableState<Long> mutableState18, MutableState<Long> mutableState19, MutableState<ScheduledTask> mutableState20, Continuation<? super ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$3$15$1$1> continuation) {
        super(2, continuation);
        this.$vm = scheduledTasksViewModel;
        this.$isNew = z;
        this.$onBack = function0;
        this.$taskId = str;
        this.$label$delegate = mutableState;
        this.$prompt$delegate = mutableState2;
        this.$hour$delegate = mutableState3;
        this.$minute$delegate = mutableState4;
        this.$repeatMode$delegate = mutableState5;
        this.$customDays$delegate = mutableState6;
        this.$enabled$delegate = mutableState7;
        this.$createdAt$delegate = mutableState8;
        this.$lastFiredAt$delegate = mutableState9;
        this.$lastResultPreview$delegate = mutableState10;
        this.$lastResultSessionId$delegate = mutableState11;
        this.$targetKind$delegate = mutableState12;
        this.$targetSessionId$delegate = mutableState13;
        this.$targetMessageId$delegate = mutableState14;
        this.$modelBinding$delegate = mutableState15;
        this.$thinkingLevel$delegate = mutableState16;
        this.$prefillToolCall$delegate = mutableState17;
        this.$startDateMs$delegate = mutableState18;
        this.$endDateMs$delegate = mutableState19;
        this.$fixedTriggerTask$delegate = mutableState20;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$3$15$1$1(this.$vm, this.$isNew, this.$onBack, this.$taskId, this.$label$delegate, this.$prompt$delegate, this.$hour$delegate, this.$minute$delegate, this.$repeatMode$delegate, this.$customDays$delegate, this.$enabled$delegate, this.$createdAt$delegate, this.$lastFiredAt$delegate, this.$lastResultPreview$delegate, this.$lastResultSessionId$delegate, this.$targetKind$delegate, this.$targetSessionId$delegate, this.$targetMessageId$delegate, this.$modelBinding$delegate, this.$thinkingLevel$delegate, this.$prefillToolCall$delegate, this.$startDateMs$delegate, this.$endDateMs$delegate, this.$fixedTriggerTask$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (this.$vm.upsert(ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$currentTask(this.$taskId, this.$label$delegate, this.$prompt$delegate, this.$hour$delegate, this.$minute$delegate, this.$repeatMode$delegate, this.$customDays$delegate, this.$enabled$delegate, this.$createdAt$delegate, this.$lastFiredAt$delegate, this.$lastResultPreview$delegate, this.$lastResultSessionId$delegate, this.$targetKind$delegate, this.$targetSessionId$delegate, this.$targetMessageId$delegate, this.$modelBinding$delegate, this.$thinkingLevel$delegate, this.$prefillToolCall$delegate, this.$vm, this.$startDateMs$delegate, this.$endDateMs$delegate, this.$fixedTriggerTask$delegate), this.$isNew, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case TextAttributes.BOLD /* 1 */:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.$onBack.invoke();
        return Unit.INSTANCE;
    }
}
