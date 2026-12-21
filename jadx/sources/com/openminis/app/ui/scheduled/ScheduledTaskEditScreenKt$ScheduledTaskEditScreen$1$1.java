package com.openminis.app.ui.scheduled;

import androidx.compose.runtime.MutableState;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.scheduled.PrefilledToolCall;
import com.openminis.app.scheduled.ScheduledRepeatMode;
import com.openminis.app.scheduled.ScheduledTargetMode;
import com.openminis.app.scheduled.ScheduledTask;
import com.openminis.app.ui.terminal.emulator.TextAttributes;
import com.openminis.app.usage.UsageReportBuilder;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ScheduledTaskEditScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes26.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", UsageReportBuilder.UNKNOWN_MODEL, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, TextAttributes.BOLD, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$1$1", f = "ScheduledTaskEditScreen.kt", i = {0, TextAttributes.BOLD}, l = {146, 198}, m = "invokeSuspend", n = {"$this$LaunchedEffect", "sid"}, s = {"L$0", "L$0"})
final class ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Long> $createdAt$delegate;
    final /* synthetic */ MutableState<Set<Integer>> $customDays$delegate;
    final /* synthetic */ MutableState<Boolean> $enabled$delegate;
    final /* synthetic */ MutableState<Long> $endDateMs$delegate;
    final /* synthetic */ MutableState<ScheduledTask> $fixedTriggerTask$delegate;
    final /* synthetic */ MutableState<Integer> $hour$delegate;
    final /* synthetic */ MutableState<String> $label$delegate;
    final /* synthetic */ MutableState<Long> $lastFiredAt$delegate;
    final /* synthetic */ MutableState<String> $lastResultPreview$delegate;
    final /* synthetic */ MutableState<String> $lastResultSessionId$delegate;
    final /* synthetic */ MutableState<Boolean> $loaded$delegate;
    final /* synthetic */ MutableState<Integer> $minute$delegate;
    final /* synthetic */ MutableState<String> $modelBinding$delegate;
    final /* synthetic */ MutableState<String> $modelDisplay$delegate;
    final /* synthetic */ Function0<Unit> $onBack;
    final /* synthetic */ MutableState<PrefilledToolCall> $prefillToolCall$delegate;
    final /* synthetic */ MutableState<String> $prompt$delegate;
    final /* synthetic */ MutableState<ScheduledRepeatMode> $repeatMode$delegate;
    final /* synthetic */ MutableState<Long> $startDateMs$delegate;
    final /* synthetic */ MutableState<TargetKind> $targetKind$delegate;
    final /* synthetic */ MutableState<String> $targetMessageId$delegate;
    final /* synthetic */ MutableState<String> $targetSessionId$delegate;
    final /* synthetic */ MutableState<String> $targetSessionTitle$delegate;
    final /* synthetic */ String $taskId;
    final /* synthetic */ MutableState<ThinkingLevel> $thinkingLevel$delegate;
    final /* synthetic */ ScheduledTasksViewModel $vm;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$1$1(String str, ScheduledTasksViewModel scheduledTasksViewModel, MutableState<Boolean> mutableState, Function0<Unit> function0, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<ScheduledRepeatMode> mutableState4, MutableState<Set<Integer>> mutableState5, MutableState<Integer> mutableState6, MutableState<Integer> mutableState7, MutableState<Boolean> mutableState8, MutableState<Long> mutableState9, MutableState<Long> mutableState10, MutableState<String> mutableState11, MutableState<String> mutableState12, MutableState<Long> mutableState13, MutableState<Long> mutableState14, MutableState<TargetKind> mutableState15, MutableState<String> mutableState16, MutableState<String> mutableState17, MutableState<String> mutableState18, MutableState<String> mutableState19, MutableState<ThinkingLevel> mutableState20, MutableState<PrefilledToolCall> mutableState21, MutableState<ScheduledTask> mutableState22, MutableState<String> mutableState23, Continuation<? super ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$1$1> continuation) {
        super(2, continuation);
        this.$taskId = str;
        this.$vm = scheduledTasksViewModel;
        this.$loaded$delegate = mutableState;
        this.$onBack = function0;
        this.$label$delegate = mutableState2;
        this.$prompt$delegate = mutableState3;
        this.$repeatMode$delegate = mutableState4;
        this.$customDays$delegate = mutableState5;
        this.$hour$delegate = mutableState6;
        this.$minute$delegate = mutableState7;
        this.$enabled$delegate = mutableState8;
        this.$createdAt$delegate = mutableState9;
        this.$lastFiredAt$delegate = mutableState10;
        this.$lastResultPreview$delegate = mutableState11;
        this.$lastResultSessionId$delegate = mutableState12;
        this.$startDateMs$delegate = mutableState13;
        this.$endDateMs$delegate = mutableState14;
        this.$targetKind$delegate = mutableState15;
        this.$targetSessionId$delegate = mutableState16;
        this.$targetMessageId$delegate = mutableState17;
        this.$modelBinding$delegate = mutableState18;
        this.$modelDisplay$delegate = mutableState19;
        this.$thinkingLevel$delegate = mutableState20;
        this.$prefillToolCall$delegate = mutableState21;
        this.$fixedTriggerTask$delegate = mutableState22;
        this.$targetSessionTitle$delegate = mutableState23;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Continuation<Unit> scheduledTaskEditScreenKt$ScheduledTaskEditScreen$1$1 = new ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$1$1(this.$taskId, this.$vm, this.$loaded$delegate, this.$onBack, this.$label$delegate, this.$prompt$delegate, this.$repeatMode$delegate, this.$customDays$delegate, this.$hour$delegate, this.$minute$delegate, this.$enabled$delegate, this.$createdAt$delegate, this.$lastFiredAt$delegate, this.$lastResultPreview$delegate, this.$lastResultSessionId$delegate, this.$startDateMs$delegate, this.$endDateMs$delegate, this.$targetKind$delegate, this.$targetSessionId$delegate, this.$targetMessageId$delegate, this.$modelBinding$delegate, this.$modelDisplay$delegate, this.$thinkingLevel$delegate, this.$prefillToolCall$delegate, this.$fixedTriggerTask$delegate, this.$targetSessionTitle$delegate, continuation);
        scheduledTaskEditScreenKt$ScheduledTaskEditScreen$1$1.L$0 = obj;
        return scheduledTaskEditScreenKt$ScheduledTaskEditScreen$1$1;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:18:0x005a  */
    /* JADX WARN: Code duplicated, block: B:20:0x0063  */
    /* JADX WARN: Code duplicated, block: B:22:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:23:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:25:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:26:0x0104  */
    /* JADX WARN: Code duplicated, block: B:28:0x0108  */
    /* JADX WARN: Code duplicated, block: B:29:0x0128  */
    /* JADX WARN: Code duplicated, block: B:31:0x012c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0146  */
    /* JADX WARN: Code duplicated, block: B:35:0x015f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0165  */
    /* JADX WARN: Code duplicated, block: B:40:0x0178  */
    /* JADX WARN: Code duplicated, block: B:46:0x0194  */
    /* JADX WARN: Code duplicated, block: B:49:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:50:0x01de  */
    /* JADX WARN: Code duplicated, block: B:53:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:56:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:58:0x0200 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x0201  */
    /* JADX WARN: Code duplicated, block: B:63:0x0212  */
    /* JADX WARN: Code duplicated, block: B:69:0x022a  */
    /* JADX WARN: Code duplicated, block: B:73:0x023b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0225 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x018f A[SYNTHETIC] */
    public final Object invokeSuspend(Object $result) throws NoWhenBranchMatchedException {
        ScheduledTask existing;
        ScheduledTargetMode.AppendToSession targetMode;
        Iterator it;
        Object element$iv;
        ScheduledTasksViewModel.ModelOption entry;
        ScheduledTasksViewModel.ModelOption it2;
        boolean z;
        String sid;
        MutableState<String> mutableState;
        Object objListSessions$default;
        String sid2;
        Iterator it3;
        Object element$iv2;
        ScheduledTasksViewModel.SessionOption it4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CoroutineScope $this$LaunchedEffect = (CoroutineScope) this.L$0;
                if (this.$taskId == null) {
                    ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$23(this.$loaded$delegate, true);
                    return Unit.INSTANCE;
                }
                this.L$0 = $this$LaunchedEffect;
                this.label = 1;
                Object obj = this.$vm.get(this.$taskId, (Continuation) this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = obj;
                existing = (ScheduledTask) $result;
                if (existing == null) {
                    this.$onBack.invoke();
                    return Unit.INSTANCE;
                }
                ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$2(this.$label$delegate, existing.getLabel());
                ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$5(this.$prompt$delegate, existing.getPrompt());
                ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$8(this.$repeatMode$delegate, existing.getRepeatMode());
                ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$11(this.$customDays$delegate, existing.getCustomDays());
                ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$14(this.$hour$delegate, existing.getTimeOfDayHour());
                ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$17(this.$minute$delegate, existing.getTimeOfDayMinute());
                ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$20(this.$enabled$delegate, existing.getEnabled());
                ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$26(this.$createdAt$delegate, existing.getCreatedAt());
                this.$lastFiredAt$delegate.setValue(existing.getLastFiredAt());
                this.$lastResultPreview$delegate.setValue(existing.getLastResultPreview());
                this.$lastResultSessionId$delegate.setValue(existing.getLastResultSessionId());
                ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$65(this.$startDateMs$delegate, existing.getStartDateMs());
                ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$68(this.$endDateMs$delegate, existing.getEndDateMs());
                targetMode = existing.getTargetMode();
                if (Intrinsics.areEqual(targetMode, ScheduledTargetMode.NewSession.INSTANCE)) {
                    ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$38(this.$targetKind$delegate, TargetKind.NEW);
                } else if (targetMode instanceof ScheduledTargetMode.AppendToSession) {
                    ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$38(this.$targetKind$delegate, TargetKind.FOLLOW_UP);
                    ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$41(this.$targetSessionId$delegate, targetMode.getSessionId());
                } else if (targetMode instanceof ScheduledTargetMode.RerunMessage) {
                    ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$38(this.$targetKind$delegate, TargetKind.RERUN);
                    ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$41(this.$targetSessionId$delegate, ((ScheduledTargetMode.RerunMessage) targetMode).getSessionId());
                    ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$47(this.$targetMessageId$delegate, ((ScheduledTargetMode.RerunMessage) targetMode).getMessageId());
                } else {
                    if (targetMode instanceof ScheduledTargetMode.ChildOfCurrent) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$38(this.$targetKind$delegate, TargetKind.AGENT);
                    ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$41(this.$targetSessionId$delegate, ((ScheduledTargetMode.ChildOfCurrent) targetMode).getSessionId());
                }
                if (existing.getModelBinding() != null) {
                    ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$53(this.$modelBinding$delegate, existing.getModelBinding());
                    ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$56(this.$modelDisplay$delegate, this.$vm.describeBinding(existing.getModelBinding()));
                } else if (existing.getModelId() != null) {
                    Iterable $this$firstOrNull$iv = this.$vm.listModels();
                    it = $this$firstOrNull$iv.iterator();
                    do {
                        if (it.hasNext()) {
                            element$iv = it.next();
                            it2 = (ScheduledTasksViewModel.ModelOption) element$iv;
                        } else {
                            element$iv = null;
                        }
                        entry = (ScheduledTasksViewModel.ModelOption) element$iv;
                        if (entry != null) {
                            ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$53(this.$modelBinding$delegate, "{\"type\":\"entry\",\"entryId\":\"" + entry.getEntryId() + "\"}");
                            ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$56(this.$modelDisplay$delegate, entry.getDisplayName());
                        }
                    } while (!Intrinsics.areEqual(it2.getModelId(), existing.getModelId()));
                    entry = (ScheduledTasksViewModel.ModelOption) element$iv;
                    if (entry != null) {
                        ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$53(this.$modelBinding$delegate, "{\"type\":\"entry\",\"entryId\":\"" + entry.getEntryId() + "\"}");
                        ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$56(this.$modelDisplay$delegate, entry.getDisplayName());
                    }
                }
                ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$59(this.$thinkingLevel$delegate, existing.getThinkingLevel());
                this.$prefillToolCall$delegate.setValue(existing.getPrefillToolCall());
                MutableState<ScheduledTask> mutableState2 = this.$fixedTriggerTask$delegate;
                if (existing.isCalendar()) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    existing = null;
                }
                mutableState2.setValue(existing);
                sid = ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$40(this.$targetSessionId$delegate);
                if (sid != null) {
                    ScheduledTasksViewModel scheduledTasksViewModel = this.$vm;
                    mutableState = this.$targetSessionTitle$delegate;
                    this.L$0 = sid;
                    this.L$1 = mutableState;
                    this.label = 2;
                    objListSessions$default = ScheduledTasksViewModel.listSessions$default(scheduledTasksViewModel, 0, this, 1, null);
                    if (objListSessions$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    sid2 = sid;
                    $result = objListSessions$default;
                    Iterable $this$firstOrNull$iv2 = (Iterable) $result;
                    it3 = $this$firstOrNull$iv2.iterator();
                    do {
                        if (it3.hasNext()) {
                            element$iv2 = it3.next();
                            it4 = (ScheduledTasksViewModel.SessionOption) element$iv2;
                        } else {
                            element$iv2 = null;
                        }
                        ScheduledTasksViewModel.SessionOption sessionOption = (ScheduledTasksViewModel.SessionOption) element$iv2;
                        ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$44(mutableState, sessionOption != null ? sessionOption.getTitle() : null);
                    } while (!Intrinsics.areEqual(it4.getId(), sid2));
                    ScheduledTasksViewModel.SessionOption sessionOption2 = (ScheduledTasksViewModel.SessionOption) element$iv2;
                    ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$44(mutableState, sessionOption2 != null ? sessionOption2.getTitle() : null);
                }
                ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$23(this.$loaded$delegate, true);
                return Unit.INSTANCE;
            case TextAttributes.BOLD /* 1 */:
                ResultKt.throwOnFailure($result);
                existing = (ScheduledTask) $result;
                if (existing == null) {
                    this.$onBack.invoke();
                    return Unit.INSTANCE;
                }
                ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$2(this.$label$delegate, existing.getLabel());
                ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$5(this.$prompt$delegate, existing.getPrompt());
                ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$8(this.$repeatMode$delegate, existing.getRepeatMode());
                ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$11(this.$customDays$delegate, existing.getCustomDays());
                ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$14(this.$hour$delegate, existing.getTimeOfDayHour());
                ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$17(this.$minute$delegate, existing.getTimeOfDayMinute());
                ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$20(this.$enabled$delegate, existing.getEnabled());
                ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$26(this.$createdAt$delegate, existing.getCreatedAt());
                this.$lastFiredAt$delegate.setValue(existing.getLastFiredAt());
                this.$lastResultPreview$delegate.setValue(existing.getLastResultPreview());
                this.$lastResultSessionId$delegate.setValue(existing.getLastResultSessionId());
                ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$65(this.$startDateMs$delegate, existing.getStartDateMs());
                ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$68(this.$endDateMs$delegate, existing.getEndDateMs());
                targetMode = existing.getTargetMode();
                if (Intrinsics.areEqual(targetMode, ScheduledTargetMode.NewSession.INSTANCE)) {
                    ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$38(this.$targetKind$delegate, TargetKind.NEW);
                } else if (targetMode instanceof ScheduledTargetMode.AppendToSession) {
                    ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$38(this.$targetKind$delegate, TargetKind.FOLLOW_UP);
                    ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$41(this.$targetSessionId$delegate, targetMode.getSessionId());
                } else if (targetMode instanceof ScheduledTargetMode.RerunMessage) {
                    ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$38(this.$targetKind$delegate, TargetKind.RERUN);
                    ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$41(this.$targetSessionId$delegate, ((ScheduledTargetMode.RerunMessage) targetMode).getSessionId());
                    ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$47(this.$targetMessageId$delegate, ((ScheduledTargetMode.RerunMessage) targetMode).getMessageId());
                } else {
                    if (targetMode instanceof ScheduledTargetMode.ChildOfCurrent) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$38(this.$targetKind$delegate, TargetKind.AGENT);
                    ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$41(this.$targetSessionId$delegate, ((ScheduledTargetMode.ChildOfCurrent) targetMode).getSessionId());
                }
                if (existing.getModelBinding() != null) {
                    ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$53(this.$modelBinding$delegate, existing.getModelBinding());
                    ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$56(this.$modelDisplay$delegate, this.$vm.describeBinding(existing.getModelBinding()));
                } else if (existing.getModelId() != null) {
                    Iterable $this$firstOrNull$iv3 = this.$vm.listModels();
                    it = $this$firstOrNull$iv3.iterator();
                    do {
                        if (it.hasNext()) {
                            element$iv = it.next();
                            it2 = (ScheduledTasksViewModel.ModelOption) element$iv;
                        } else {
                            element$iv = null;
                        }
                        entry = (ScheduledTasksViewModel.ModelOption) element$iv;
                        if (entry != null) {
                            ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$53(this.$modelBinding$delegate, "{\"type\":\"entry\",\"entryId\":\"" + entry.getEntryId() + "\"}");
                            ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$56(this.$modelDisplay$delegate, entry.getDisplayName());
                        }
                    } while (!Intrinsics.areEqual(it2.getModelId(), existing.getModelId()));
                    entry = (ScheduledTasksViewModel.ModelOption) element$iv;
                    if (entry != null) {
                        ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$53(this.$modelBinding$delegate, "{\"type\":\"entry\",\"entryId\":\"" + entry.getEntryId() + "\"}");
                        ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$56(this.$modelDisplay$delegate, entry.getDisplayName());
                    }
                }
                ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$59(this.$thinkingLevel$delegate, existing.getThinkingLevel());
                this.$prefillToolCall$delegate.setValue(existing.getPrefillToolCall());
                MutableState<ScheduledTask> mutableState3 = this.$fixedTriggerTask$delegate;
                if (existing.isCalendar()) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    existing = null;
                }
                mutableState3.setValue(existing);
                sid = ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$40(this.$targetSessionId$delegate);
                if (sid != null) {
                    ScheduledTasksViewModel scheduledTasksViewModel2 = this.$vm;
                    mutableState = this.$targetSessionTitle$delegate;
                    this.L$0 = sid;
                    this.L$1 = mutableState;
                    this.label = 2;
                    objListSessions$default = ScheduledTasksViewModel.listSessions$default(scheduledTasksViewModel2, 0, this, 1, null);
                    if (objListSessions$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    sid2 = sid;
                    $result = objListSessions$default;
                    Iterable $this$firstOrNull$iv4 = (Iterable) $result;
                    it3 = $this$firstOrNull$iv4.iterator();
                    do {
                        if (it3.hasNext()) {
                            element$iv2 = it3.next();
                            it4 = (ScheduledTasksViewModel.SessionOption) element$iv2;
                        } else {
                            element$iv2 = null;
                        }
                        ScheduledTasksViewModel.SessionOption sessionOption3 = (ScheduledTasksViewModel.SessionOption) element$iv2;
                        ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$44(mutableState, sessionOption3 != null ? sessionOption3.getTitle() : null);
                    } while (!Intrinsics.areEqual(it4.getId(), sid2));
                    ScheduledTasksViewModel.SessionOption sessionOption4 = (ScheduledTasksViewModel.SessionOption) element$iv2;
                    ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$44(mutableState, sessionOption4 != null ? sessionOption4.getTitle() : null);
                }
                ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$23(this.$loaded$delegate, true);
                return Unit.INSTANCE;
            case 2:
                MutableState<String> mutableState4 = (MutableState) this.L$1;
                sid2 = (String) this.L$0;
                ResultKt.throwOnFailure($result);
                mutableState = mutableState4;
                Iterable $this$firstOrNull$iv5 = (Iterable) $result;
                it3 = $this$firstOrNull$iv5.iterator();
                do {
                    if (it3.hasNext()) {
                        element$iv2 = it3.next();
                        it4 = (ScheduledTasksViewModel.SessionOption) element$iv2;
                    } else {
                        element$iv2 = null;
                    }
                    ScheduledTasksViewModel.SessionOption sessionOption5 = (ScheduledTasksViewModel.SessionOption) element$iv2;
                    ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$44(mutableState, sessionOption5 != null ? sessionOption5.getTitle() : null);
                    ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$23(this.$loaded$delegate, true);
                    return Unit.INSTANCE;
                } while (!Intrinsics.areEqual(it4.getId(), sid2));
                ScheduledTasksViewModel.SessionOption sessionOption6 = (ScheduledTasksViewModel.SessionOption) element$iv2;
                ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$44(mutableState, sessionOption6 != null ? sessionOption6.getTitle() : null);
                ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$23(this.$loaded$delegate, true);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
